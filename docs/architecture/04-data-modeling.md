# 04 - 数据建模

## ER 概览

```
user ──┬── token
       ├── renshianpai (人事排班)
       ├── kaoqin (考勤)
       └── gongzi (工资)

dingdan (订单) ──┬── chengpinjianyan (检验)
                 └── chengyichuku (出库)

chengyicangku (仓库)
news (新闻公告)
config (系统配置)
```

## 命名规范

- 数据库表名保留原始拼音 (dingdan, gongzi)，字段改英文
- 主键：BIGINT AUTO_INCREMENT
- 审计字段：create_time, update_time, create_by, update_by, deleted
- 索引：业务主键唯一索引 + 常用查询字段普通索引

## 实体模板

所有 DO 继承 BaseEntity：

```java
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dingdan")
public class OrderDO extends BaseEntity { }
```
