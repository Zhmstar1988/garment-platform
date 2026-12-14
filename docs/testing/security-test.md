# 安全测试

## 分层安全

```
┌─────────────────────────────────┐
│ 静态分析 (CI Gate)              │
│  - SonarQube 代码扫描           │
│  - Trivy 镜像漏洞               │
│  - OWASP 依赖检查               │
├─────────────────────────────────┤
│ 动态扫描                        │
│  - OWASP ZAP 主动扫描           │
│  - SQL 注入/XSS 测试            │
│  - Fuzzing                      │
├─────────────────────────────────┤
│ 渗透测试 (季度)                  │
│  - 专业团队人工测试              │
│  - 权限绕过/越权访问             │
│  - JWT 伪造                     │
└─────────────────────────────────┘
```

## 检查项

- [ ] JWT 过期强制失效
- [ ] 密码不再以明文存在内存/日志
- [ ] SQL 注入 (MyBatis 参数化)
- [ ] XSS (输入转义)
- [ ] CSRF (SameSite Cookie)
- [ ] 越权访问 (@PreAuthorize)
- [ ] CORS 严格配置
- [ ] 敏感信息脱敏 (日志/响应)
- [ ] HTTPS 强制
- [ ] Istio mTLS 强制

## OWASP Top 10 覆盖

A01 破损访问控制 - Gateway + @PreAuthorize
A02 加密机制失效 - BCrypt + HTTPS + mTLS
A03 注入 - MyBatis 参数化 + Druid SQL 防火墙
A04 不安全设计 - Sentinel 限流 + Seata 事务
A05 安全配置错误 - Nacos + Istio 默认关闭所有端口
A06 易受攻击/过时组件 - 定期 Trivy 扫描
A07 身份认证失败 - JWT + Redis 主动失效
A08 软件和数据完整性 - 镜像签名 + Trivy
A09 安全日志和监控 - Prometheus + Zipkin
A10 服务器端请求伪造 - URL 白名单
