# E2E 端到端测试

## 目标

从 Gateway 入口验证完整用户路径，覆盖多服务联动。

## 典型场景

```
场景1: 用户注册 → 登录 → 创建订单 → 出库
场景2: 排班 → 打卡考勤 → 生成工资
场景3: 检验合格 → 入库 → 出库 → 通知
```

## RestAssured 示例

```java
@Test
void should_complete_order_flow() {
    String token = given()
        .contentType(ContentType.JSON)
        .body("{\"username\":\"admin\",\"password\":\"admin\"}")
        .when().post("/api/auth/login")
        .then().statusCode(200)
        .extract().jsonPath().getString("data");

    given()
        .header("Authorization", "Bearer " + token)
        .contentType(ContentType.JSON)
        .body("{\"customer\":\"张三\",\"quantity\":100}")
        .when().post("/api/order/orders")
        .then().statusCode(200);
}
```
