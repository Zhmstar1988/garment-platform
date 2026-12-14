package com.garment.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;

/**
 * 基于 Redis + Lua 脚本的高性能限流过滤器
 * - 支持每秒/每分钟滑动窗口
 * - Key: rate_limit:{ip}:{path}:{yyyyMMddHHmm}
 * - 超过阈值返回 429 + Retry-After
 */
@Component
public class RateLimitFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(RateLimitFilter.class);
    private static final DateTimeFormatter MINUTE_FMT = DateTimeFormatter.ofPattern("yyyyMMddHHmm");

    @Autowired
    private ReactiveStringRedisTemplate redisTemplate;

    @Value("${gateway.rate-limit.per-minute:60}")
    private int perMinute;

    @Value("${gateway.rate-limit.per-second:10}")
    private int perSecond;

    /**
     * Lua 原子脚本：限流 + 自动过期
     * KEYS[1] = 每分钟计数 key
     * KEYS[2] = 每秒计数 key
     * ARGV[1] = perMinute 阈值
     * ARGV[2] = perSecond 阈值
     * ARGV[3] = 过期秒数
     */
    private static final DefaultRedisScript<Long> RATE_LIMIT_SCRIPT = new DefaultRedisScript<>(
            "local minuteKey = KEYS[1]; " +
            "local secondKey = KEYS[2]; " +
            "local minuteCount = tonumber(redis.call('GET', minuteKey) or '0'); " +
            "local secondCount = tonumber(redis.call('GET', secondKey) or '0'); " +
            "if minuteCount >= tonumber(ARGV[1]) or secondCount >= tonumber(ARGV[2]) then " +
            "    return 0; " +
            "end; " +
            "redis.call('INCR', minuteKey); " +
            "redis.call('EXPIRE', minuteKey, ARGV[3]); " +
            "redis.call('INCR', secondKey); " +
            "redis.call('EXPIRE', secondKey, 2); " +
            "return 1;"
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();
        String ip = getClientIp(request);
        String minute = LocalDateTime.now().format(MINUTE_FMT);

        String minuteKey = "rate_limit:" + ip + ":" + path + ":" + minute;
        String secondKey = "rate_limit:" + ip + ":" + path + ":second";

        List<String> keys = List.of(minuteKey, secondKey);

        return redisTemplate.execute(RATE_LIMIT_SCRIPT, keys,
                        String.valueOf(perMinute),
                        String.valueOf(perSecond),
                        "60")
                .defaultIfEmpty(1L)
                .flatMap(allowed -> {
                    if (allowed == 1L) {
                        return chain.filter(exchange);
                    } else {
                        log.warn("[RateLimitFilter] 触发限流, ip={}, path={}, minuteKey={}", ip, path, minuteKey);
                        return tooManyRequests(exchange);
                    }
                })
                .onErrorResume(e -> {
                    // Redis 异常时降级放行
                    log.error("[RateLimitFilter] Redis 异常，降级放行: {}", e.getMessage());
                    return chain.filter(exchange);
                });
    }

    private String getClientIp(ServerHttpRequest request) {
        // 优先取 X-Forwarded-For
        String xff = request.getHeaders().getFirst("X-Forwarded-For");
        if (xff != null && !xff.isEmpty()) {
            return xff.split(",")[0].trim();
        }
        InetSocketAddress remote = request.getRemoteAddress();
        return remote != null ? remote.getAddress().getHostAddress() : "unknown";
    }

    private Mono<Void> tooManyRequests(ServerWebExchange exchange) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        response.getHeaders().set("Retry-After", "1");
        String body = "{\"code\":429,\"msg\":\"请求过于频繁，请稍后重试\"}";
        DataBuffer buffer = response.bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() {
        return -99;
    }
}
