package com.garment.warehouse.entity.do;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.garment.common.core.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 成衣仓库 DO - 映射原始 chengyicangku 表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("chengyicangku")
public class GarmentStockDO extends BaseEntity {

    @TableField(value = "chengpinbianhao")
    private String chengpinbianhao;

    @TableField(value = "chengpinmingcheng")
    private String chengpinmingcheng;

    @TableField(value = "shifouhege")
    private String shifouhege;

    @TableField(value = "jianyanren")
    private String jianyanren;

    @TableField(value = "jianyanshijian")
    private LocalDateTime jianyanshijian;

    @TableField(value = "shuliang")
    private String shuliang;

    @TableField(value = "rukushijian")
    private LocalDateTime rukushijian;
}
