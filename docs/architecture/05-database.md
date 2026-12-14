# 05 - 数据库设计

## 1. 技术栈

- **MySQL 8.0.33** - 主存储
- **MyBatis-Plus 3.5.5** - ORM
- **Druid** - 连接池
- **ShardingSphere 5.5.1** - 预留分片能力
- **Flyway 10.10.0** - Schema 版本管理

## 2. 连接池配置

```yaml
druid:
  initial-size: 5
  min-idle: 10
  max-active: 50
  max-wait: 60000
  validation-query: SELECT 1
  test-while-idle: true
  pool-prepared-statements: true
```

## 3. 预留分片策略

单机阶段使用单库 `garment_platform`，如需扩展：

- 用户维度：按 user_id 取模分表
- 订单维度：按 order_no 哈希分库
- 工资维度：按 period (年月) 分表
- 历史数据可迁到 ClickHouse

## 4. Seata AT undo_log

每个参与 XA 事务的数据库需创建 `undo_log` 表（见 db/seata-undo-log.sql）。
