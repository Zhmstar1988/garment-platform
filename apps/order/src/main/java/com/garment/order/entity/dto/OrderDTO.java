package com.garment.order.entity.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 订单 DTO - 对应原始 dingdan 表
 */
@Data
public class OrderDTO {
    private Long id;
    private String dingdanbianhao;     // 订单编号
    private String kehuxingming;       // 客户姓名
    private String lianxidianhua;      // 联系电话
    private String shengchanwupin;     // 生产物品
    private String shengchanshuliang;  // 生产数量
    private String shengchanyuanliao;  // 生产原料
    private LocalDateTime xiadanshijian; // 下单时间
    private String shengchanjindu;     // 生产进度
}
