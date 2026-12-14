# 11 - 高并发设计

## 1. 入口层

- **Gateway 集群** 2 副本起步，HPA 自动扩缩
- **Sentinel 限流** - QPS 阈值 + 并发线程数双重保护
- **请求削峰** - RocketMQ 异步解耦写请求

## 2. 服务层

- **无状态服务** - 可随时水平扩容
- **HPA 自动伸缩** - 目标 CPU 70% / 内存 80%
- **OpenFeign 配置**
  ```yaml
  connectTimeout: 5000
  readTimeout: 10000
  max-connections: 200
  ```

## 3. 数据层

- **Redis Cluster** 热点数据缓存，减轻 DB 压力
- **MySQL 读写分离** - ShardingSphere 预留
- **ClickHouse** 历史分析查询 offload

## 4. 线程池隔离

```java
ThreadPoolTaskExecutor orderExecutor = new ThreadPoolTaskExecutor();
orderExecutor.setCorePoolSize(20);
orderExecutor.setMaxPoolSize(100);
orderExecutor.setQueueCapacity(500);
orderExecutor.setRejectedExecutionHandler(new CallerRunsPolicy());
```

## 5. 典型高并发场景 - 订单创建

```
用户下单 (QPS=10000)
  │
  ├─ Gateway 限流 (QPS=15000 通过)
  │
  ├─ Redis 检查库存 (O(1))
  │
  ├─ 发送 RocketMQ 事务消息 (快速返回)
  │
  └─ 异步消费落库 (批量 INSERT)
```
