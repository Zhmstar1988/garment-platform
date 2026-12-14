# 集成测试

## 技术栈

- **@SpringBootTest** - Spring 上下文
- **Testcontainers** - MySQL/Redis/RocketMQ 容器化依赖
- **Flyway** - Schema 自动迁移
- **H2** - 简单场景替代 MySQL

## 示例

```java
@SpringBootTest
@Testcontainers
class OrderServiceIntegrationTest {

    @Container
    static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.0.33")
        .withDatabaseName("test_db")
        .withInitScript("db/init.sql");

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", mysql::getJdbcUrl);
        r.add("spring.datasource.username", mysql::getUsername);
        r.add("spring.datasource.password", mysql::getPassword);
    }

    @Autowired
    private OrderService orderService;

    @Test
    void should_create_order_and_persist() {
        Long id = orderService.create(buildCmd());
        assertThat(id).isNotNull();

        OrderDO found = orderMapper.selectById(id);
        assertThat(found.getOrderNo()).isNotNull();
    }
}
```
