# 08 - 分布式事务

## 技术选型

**Seata 2.0.0 AT 模式** - 对业务零侵入，自动回滚。

## 典型场景

### 订单创建 + 出库 + 库存扣减

```
order-service (TM)
    ├── @GlobalTransactional
    ├── 1. INSERT dingdan          (RM: order DB)
    ├── 2. Feign → warehouse.createOut  (RM: warehouse DB)
    └── 3. Feign → warehouse.deductStock (RM: warehouse DB)
           若失败 → 全局回滚 undo_log
```

## 配置要点

- 每个 DB 创建 `undo_log` 表
- 业务方法加 `@GlobalTransactional`
- 跨服务调用必须走 OpenFeign（传递 XID）
- `seata.enable-auto-data-source-proxy: true`

## 注意事项

- **幂等** - 每个 RM 操作需幂等
- **超时** - Seata 默认 60s，可全局/单事务调整
- **锁粒度** - AT 模式占用行锁，避免长事务
- **隔离性** - 默认读未提交，高一致性需求改全局锁
- **回滚失败** - 自动重试 + 告警通知人工介入
