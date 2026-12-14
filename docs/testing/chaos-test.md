# 混沌工程测试

## 目标

验证微服务在故障场景下的韧性。

## 故障场景

| 类别 | 场景 | 验证目标 |
|------|------|---------|
| 资源 | CPU 打满某 Pod | Sentinel 限流 |
| 网络 | 延迟 500ms | Feign 超时重试 |
| 网络 | 丢包 30% | 熔断触发 |
| 网络 | 服务不可达 | 降级返回 mock |
| 负载 | 10x QPS | HPA 自动扩容 |

## Chaos Mesh 示例

```yaml
apiVersion: chaos-mesh.org/v1alpha1
kind: NetworkChaos
metadata:
  name: delay-order-service
spec:
  action: delay
  mode: one
  selector:
    namespaces: [garment-platform]
    labelSelectors:
      app: order-service
  delay:
    latency: "500ms"
```

## 验收

- 注入故障后 5min 内自动恢复
- 降级功能可用
- 数据不丢失
- 不级联雪崩
