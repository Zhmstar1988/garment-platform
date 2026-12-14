# 单元测试

## 目标

覆盖 Service 和 Utils 层业务逻辑，不启动 Spring 容器。

## 示例

```java
@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private OrderServiceImpl orderService;

    @Test
    void should_create_order_successfully() {
        CreateOrderCmd cmd = new CreateOrderCmd();
        cmd.setCustomer("张三");
        cmd.setQuantity(100);

        given(orderMapper.insert(any())).willReturn(1);

        Long id = orderService.create(cmd);

        assertThat(id).isNotNull();
        verify(orderMapper).insert(any(OrderDO.class));
    }
}
```

## 覆盖率要求

- 业务 Service: **≥ 80%**
- 工具类: **≥ 90%**
- Controller: ≥ 60%
- 全局目标: **≥ 70%**

## 命令

```bash
mvn test jacoco:report
# 打开 target/site/jacoco/index.html
```
