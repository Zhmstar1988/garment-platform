# 01 - 架构总览

## 单体到微服务对比

| 维度 | 原始单体 | 微服务平台 |
|------|---------|-----------|
| 部署单元 | 单一 JAR | 12 独立服务 |
| 技术栈 | Java 8 + Spring Boot 2.2.2 | Java 17 + Spring Boot 3.2.5 + Cloud 2023 |
| 数据访问 | 单库 | 单库 + ShardingSphere 分片 |
| 注册发现 | 无 | Nacos 2.3.2 |
| 配置 | application.yml | Nacos Config 动态 |
| 限流熔断 | 无 | Sentinel 1.8.6 |
| 分布式事务 | 无 | Seata 2.0.0 AT |
| 缓存 | 无 | Redis Cluster + Redisson |
| 消息队列 | 无 | RocketMQ 5.2.0 |
| 搜索 | 无 | Elasticsearch 8.13 |
| 可观测性 | 无 | Prometheus + Grafana + Zipkin |
| 安全 | 拦截器 | Gateway + JWT + OAuth2 |
| 部署 | 手工 | Docker Compose / Helm / ArgoCD |
| 弹性伸缩 | 无 | HPA + Istio |

## 12 个微服务

| 服务 | 端口 | 职责 |
|------|------|------|
| gateway | 8080 | 网关路由、鉴权、限流、熔断 |
| auth | 8081 | JWT 认证、OAuth2 |
| user | 8082 | 用户/管理员 |
| order | 8083 | 订单管理 |
| hr | 8084 | 人事排班 |
| attendance | 8085 | 考勤管理 |
| payroll | 8086 | 工资管理 |
| warehouse | 8087 | 成衣仓库+出库 |
| inspection | 8088 | 成品检验 |
| notification | 8089 | 新闻/消息 |
| search | 8090 | 搜索聚合 (ES) |
| ops | 8091 | 运维配置 |
