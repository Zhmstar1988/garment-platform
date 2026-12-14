# 测试策略总览

## 金字塔模型

```
        /\ E2E (10%) - User Journey via Gateway
       /  \
      /集成 \ (20%) - 跨服务 + DB + MQ
     /______\
    / 单元    \ (70%) - Service + Utils
   /__________\
```

## 测试分层

| 层级 | 目标 | 工具 | 频率 |
|------|------|------|------|
| Unit | Service/Utils 逻辑 | JUnit 5 + Mockito | 每次提交 |
| Integration | DB/MQ/Redis 交互 | Testcontainers + @SpringBootTest | 每次提交 |
| Contract | 服务间契约 | Spring Cloud Contract | CI |
| E2E | 完整用户路径 | RestAssured + Playwright | 预发部署后 |
| Load | 性能/容量 | k6 + JMeter | 每周 + 大版本前 |
| Chaos | 韧性 | Chaos Mesh | 预发环境定期 |
| Security | 漏洞/渗透 | Trivy + OWASP ZAP | CI + 每周 |

## 环境矩阵

| 环境 | 用途 | 数据 |
|------|------|------|
| Local | 开发单元测试 | H2/Testcontainers |
| DEV | 联调 | 共享测试库 |
| SIT | 集成/E2E | 脱敏生产快照 |
| Staging | 灰度验证 | 同生产拓扑 |
| Production | 线上 | 真实数据 |
