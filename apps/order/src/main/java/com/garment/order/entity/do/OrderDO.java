package com.garment.order.entity.do;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.garment.common.core.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 订单 DO - 映射原始 dingdan 表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dingdan")
public class OrderDO extends BaseEntity {

    @TableField(value = "dingdanbianhao")
    private String dingdanbianhao;

    @TableField(value = "kehuxingming")
    private String kehuxingming;

    @TableField(value = "lianxidianhua")
    private String lianxidianhua;

    @TableField(value = "shengchanwupin")
    private String shengchanwupin;

    @TableField(value = "shengchanshuliang")
    private String shengchanshuliang;

    @TableField(value = "shengchanyuanliao")
    private String shengchanyuanliao;

    @TableField(value = "xiadanshijian")
    private LocalDateTime xiadanshijian;

    @TableField(value = "shengchanjindu")
    private String shengchanjindu;

    @TableField(exist = false)
    private LocalDateTime addtime;
}
