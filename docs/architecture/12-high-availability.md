# 12 - 高可用设计

## 1. 基础设施高可用

| 组件 | HA 方案 |
|------|---------|
| Nacos | 3 节点集群 |
| MySQL | 主从复制 + MHA |
| Redis | 6 节点 Cluster (3M + 3S) |
| RocketMQ | 2 Broker + 1 Namesrv |
| Elasticsearch | 3 节点集群 |
| Prometheus | 联邦集群 + 远程存储 |

## 2. 应用高可用

- **HPA** 自动扩缩副本 (CPU/内存/自定义)
- **Pod 反亲和** - 同服务不同节点
- **PodDisruptionBudget** - 滚动更新最少可用
- **Istio 健康检查** - 自动剔除异常实例
- **优雅停机** - `server.shutdown=graceful` + 等待请求完成

## 3. 容错

```java
@CircuitBreaker(name = "warehouse", fallbackMethod = "fallback")
@RateLimiter(name = "order", fallbackMethod = "rateLimitFallback")
public R createOrder(...) { ... }
```

| 策略 | 说明 |
|------|------|
| 失败隔离 | 错误率 >50% 进入 Open 30s |
| 慢调用隔离 | RT > 2s 计入慢调用比例 |
| 限流 | 令牌桶 QPS 控制 |
| 降级 | 非核心功能返回 mock |
| 重试 | 指定次数 + 间隔 |

## 4. 灰度与回滚

- **Istio VirtualService** 流量切分 (90% stable + 10% canary)
- **Helm 版本化** - 一键 rollback
- **ArgoCD** 自动同步 + 手动干预

## 5. 可观测性闭环

```
异常产生 → Prometheus 告警 → Alertmanager 通知
   → 人工介入 → Zipkin 追踪 → 修复 → 发布
```
