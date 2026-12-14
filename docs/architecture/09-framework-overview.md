# 09 - 框架总览

## 技术栈清单

| 类别 | 组件 | 版本 |
|------|------|------|
| 语言 | Java | 17 |
| 框架 | Spring Boot | 3.2.5 |
| 微服务 | Spring Cloud | 2023.0.1 |
| 微服务增强 | Spring Cloud Alibaba | 2023.0.1.0 |
| ORM | MyBatis-Plus | 3.5.5 |
| 数据库 | MySQL | 8.0.33 |
| 分片 | ShardingSphere | 5.5.1 |
| 连接池 | Druid | 1.2.20 |
| 注册/配置 | Nacos | 2.3.2 |
| 限流熔断 | Sentinel | 1.8.6 |
| 分布式事务 | Seata | 2.0.0 |
| 消息队列 | RocketMQ | 5.2.0 |
| 缓存 | Redis Cluster + Redisson | 7.2 / 3.27.2 |
| 搜索 | Elasticsearch | 8.13.0 |
| OLAP | ClickHouse | 0.6.0 |
| JWT | nimbus-jose-jwt | 9.37.3 |
| 数据库迁移 | Flyway | 10.10.0 |
| API 文档 | Knife4j (OpenAPI 3) | 4.4.0 |
| Bean 映射 | MapStruct | 1.5.5.Final |
| 工具库 | Hutool | 5.8.26 |
| 日志 | Lombok | 1.18.32 |
| 可观测性 | Prometheus + Grafana + Zipkin | latest |
| Service Mesh | Istio | latest |
| 容器编排 | Helm + Kubernetes | - |

## 依赖版本统一管理

所有版本在根 pom.xml `<dependencyManagement>` 中集中声明，子模块仅声明 groupId + artifactId。
