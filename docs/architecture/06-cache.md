# 06 - 缓存设计

## 1. 架构

```
应用层
  │
  ├── Redisson Client (分布式锁/集合/Lua)
  │
  ├── Lettuce (Spring Data Redis)
  │
  └── Redis Cluster 6 节点 (3 Master + 3 Slave)
```

## 2. 缓存策略

| 场景 | Key 模式 | TTL | 策略 |
|------|---------|-----|------|
| 用户信息 | `user:{id}` | 30min | Cache Aside |
| JWT Token | `auth:token:{userId}` | 24h | Write Through |
| 订单状态 | `order:{id}:status` | 5min | 双删 |
| 库存 | `warehouse:stock:{garmentCode}` | - | Redisson 原子 |
| 分布式锁 | `lock:{resource}` | 30s | Redisson RLock |
| 限流计数 | `ratelimit:{ip}:{api}` | 1min | Sentinel |

## 3. Redisson 分布式锁

```java
RLock lock = redissonClient.getLock("lock:order:" + orderId);
if (lock.tryLock(3, 30, TimeUnit.SECONDS)) {
    try {
        // 库存扣减
    } finally {
        lock.unlock();
    }
}
```

## 4. 缓存穿透/击穿/雪崩防护

- **穿透** - Redis 布隆过滤器 + 空值缓存
- **击穿** - 热点 Key 永不过期 + 互斥锁重建
- **雪崩** - TTL 随机化 + Sentinel/Cluster 高可用
