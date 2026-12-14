# 03 - 架构风格

## 1. 总体风格

- **事件驱动 + 请求-响应混合** - Gateway 同步请求，RocketMQ 异步解耦
- **CQRS 轻量实践** - 写路径直连 MySQL，读路径走 ES/Search 聚合
- **Sidecar 增强** - Istio 注入 Envoy 代理处理 mTLS/限流/重试

## 2. 请求流转路径

```
用户浏览器/App
    │ HTTPS
    ▼
[Istio Ingress Gateway] ─ TLS 终止 ─┐
    │                                │
    ▼                                │
[Spring Cloud Gateway] ◄────────────┘
    │ - JWT 校验 (调用 auth-service)
    │ - Sentinel 限流
    │ - 路由匹配
    ▼
[业务微服务] (auth/user/order/...)
    │ - OpenFeign 内部调用
    │ - MySQL/Redis/RocketMQ/ES
    ▼
[响应返回] ← Gateway ← Istio ← Client
```

## 3. 技术选型依据

| 组件 | 选择 | 理由 |
|------|------|------|
| 注册中心 | Nacos | 集发现+配置，Spring Cloud Alibaba 生态 |
| 配置中心 | Nacos Config | 动态刷新，多环境管理 |
| 网关 | Spring Cloud Gateway | 响应式，与 SC 无缝集成 |
| 限流熔断 | Sentinel | 比 Hystrix 更强，Dashboard 友好 |
| 分布式事务 | Seata AT | 对业务无侵入，适合数据库操作场景 |
| 消息队列 | RocketMQ | 支持事务消息，阿里生态 |
| 缓存 | Redis Cluster + Redisson | 分布式锁/集合/Lua，Redisson 增强 |
| 搜索 | Elasticsearch 8 | 数据聚合、全文检索 |
| 链路追踪 | Zipkin + OpenTelemetry | 轻量，Spring Boot 3 原生支持 |
| Service Mesh | Istio | mTLS、流量管理、灰度发布 |
