# 性能与负载测试

## 工具选择

- **k6** - 现代化 Go 编写，CI 友好
- **JMeter** - 复杂场景脚本化
- **Grafana + InfluxDB** - 结果可视化

## k6 示例脚本

```javascript
import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  scenarios: {
    order_create: {
      executor: 'ramping-vus',
      startVUs: 0,
      stages: [
        { duration: '2m', target: 100 },
        { duration: '5m', target: 500 },
        { duration: '2m', target: 1000 },
        { duration: '3m', target: 0 },
      ],
    },
  },
  thresholds: {
    'http_req_duration': ['p(95)<1000', 'p(99)<2000'],
    'http_req_failed': ['rate<0.01'],
  },
};

export default function () {
  const res = http.post(`${__ENV.BASE_URL}/api/order/orders`, JSON.stringify({
    customer: `customer_${Math.random()}`,
    quantity: Math.floor(Math.random() * 1000),
  }));
  check(res, { 'status is 200': r => r.status === 200 });
  sleep(1);
}
```

## 指标阈值

| 指标 | OK | 警告 | 严重 |
|------|-----|------|------|
| P95 RT | < 500ms | 500-1000ms | > 1000ms |
| P99 RT | < 1s | 1-2s | > 2s |
| 错误率 | < 0.1% | 0.1-1% | > 1% |
| CPU | < 70% | 70-85% | > 85% |

## 容量规划

- 单 Gateway 至少 5000 QPS
- 单业务服务至少 3000 QPS
- Redis Cluster 总容量 ≥ 16GB
