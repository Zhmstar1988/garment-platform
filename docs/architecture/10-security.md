# 10 - 安全设计

## 分层防御

```
外部 → HTTPS + WAF → Istio Ingress (mTLS)
  → Gateway: CORS + 限流 + JWT + 黑名单
  → 业务服务: @PreAuthorize + SQL 防护 + 参数校验
  → 数据源: 凭据加密 + SSL
```

## JWT 流程

1. Client `POST /api/auth/login` → AuthService
2. AuthService 校验 + 生成 JWT (HS256) + Redis 缓存
3. Client 后续请求带 `Authorization: Bearer xxx`
4. Gateway 验证签名 + 过期 + 注入 `X-User-Id` Header
5. 业务服务 @CurrentUser 获取

## 密码加密

- BCrypt (强度 10)，原始密码永不存储
- 支持多因子扩展

## 运维安全

- K8s Secret 管理敏感配置
- Harbor 镜像签名
- Trivy + OWASP 依赖检查
