# 契约测试

## 技术栈

**Spring Cloud Contract** - Groovy DSL 或 YAML 定义 Provider/Consumer 契约。

## Provider (Order Service) 示例

```groovy
// src/test/resources/contracts/shouldReturnOrder.groovy
import org.springframework.cloud.contract.spec.Contract

Contract.make {
    description "should return order by id"
    request {
        method GET()
        url "/orders/1"
    }
    response {
        status 200
        body("""
            {
              "code": 200,
              "data": {
                "id": 1,
                "orderNo": "ORD20240001"
              }
            }
        """)
        headers { contentType(applicationJson()) }
    }
}
```

## Consumer 端验证

```bash
# 在 Consumer 项目运行, 自动拉取 stub 并验证
mvn spring-cloud-contract:stub-runner
```

## 收益

- Consumer 不需要 Provider 运行即可验证调用
- CI 中自动发现接口不兼容
- 契约即文档
