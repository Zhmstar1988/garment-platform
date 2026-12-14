# 07 - 消息队列

## 技术选型

**RocketMQ 5.2.0** - 阿里开源，支持事务消息，Spring Cloud Alibaba 生态。

## Topic 设计

| Topic | 生产者 | 消费者 | 消息类型 |
|-------|--------|--------|---------|
| `order-events` | order-service | warehouse, inspection, notification | 订单状态变更 |
| `warehouse-stock` | warehouse-service | order-service | 库存扣减结果 |
| `attendance-report` | attendance-service | payroll-service | 考勤上报 |
| `inspection-result` | inspection-service | warehouse-service | 检验结果 |
| `notification-push` | 全部 | notification-service | 系统通知 |
| `sync-to-es` | 全部 | search-service | 数据同步 |

## 可靠性保证

- **发送端** - `sendMessageWithRetry` 同步重试 2 次 + 本地消息表兜底
- **Broker** - 同步刷盘 + 同步双写（主从）
- **消费端** - 幂等消费（业务唯一键） + 至少一次消费
- **死信队列** - `%DLQ%consumer-group` 兜底异常消息

## 事务消息示例

```java
@Transactional
public void createOrder(CreateOrderCmd cmd) {
    // 1. 本地保存订单
    orderMapper.insert(order);
    // 2. 发送半消息
    rocketMQTemplate.sendMessageInTransaction("order-events", msg, order);
}
```
