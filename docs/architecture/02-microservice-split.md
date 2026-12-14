# 02 - 微服务拆分

## 1. 拆分原则

- **单一职责** - 每个服务只负责一个业务领域
- **独立部署** - 可独立构建、测试、部署、扩容
- **独立数据** - 每个服务拥有独立的数据库表
- **高内聚低耦合** - 领域内逻辑聚合，领域间通过 API 交互

## 2. 原始模块到微服务映射

| 原始模块 (Controller) | 目标微服务 | 原因 |
|----------------------|-----------|------|
| `UserController` + `YonghuController` | **user-service** | 用户/管理员统一用户域 |
| 无 (JWT 逻辑内嵌) | **auth-service** | 认证授权独立，便于复用 |
| `DingdanController` | **order-service** | 订单核心业务 |
| `RenshianpaiController` | **hr-service** | 人事排班独立域 |
| `KaoqinController` | **attendance-service** | 考勤业务独立 |
| `GongziController` | **payroll-service** | 工资业务独立，有计算密集特征 |
| `ChengyicangkuController` + `ChengyichukuController` | **warehouse-service** | 仓库入出库同属仓储域 |
| `ChengpinjianyanController` | **inspection-service** | 检验质检独立 |
| `NewsController` | **notification-service** | 新闻 + 站内消息统一通知域 |
| 无 (聚合查询) | **search-service** | 跨服务搜索、ES 聚合 |
| `ConfigController` | **ops-service** | 运维配置、系统级 |

## 3. 边界通信

```
                     ┌─────────────┐
                     │  gateway    │
                     └──────┬──────┘
                            │ Nacos Discovery
        ┌───────────────────┼───────────────────┐
        │                   │                   │
   auth-service  user-service  order-service  ...
        │                   │                   │
        └──────── OpenFeign 调用 (需要时) ──────┘
                            │
                    ┌───────┴───────┐
                    │  RocketMQ     │ (异步解耦)
                    │  Redis Cluster│ (分布式锁/缓存)
                    └───────────────┘
```

## 4. 服务依赖关系

- **auth** - 无强依赖（基础）
- **user** - 依赖 auth (Feign 验证用户)
- **order** - 依赖 user, warehouse (出库扣减)
- **warehouse** - 无强依赖
- **inspection** - 依赖 order (关联订单)
- **attendance** - 依赖 user
- **payroll** - 依赖 attendance, hr
- **hr** - 依赖 user
- **notification** - 被依赖（发消息）
- **search** - 聚合所有业务服务
- **ops** - 无强依赖
- **gateway** - 网关，依赖所有（路由）
