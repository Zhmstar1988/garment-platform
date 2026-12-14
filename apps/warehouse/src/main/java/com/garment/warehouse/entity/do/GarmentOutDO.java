package com.garment.warehouse.entity.do;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.garment.common.core.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 成衣出库 DO - 映射原始 chengyichuku 表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("chengyichuku")
public class GarmentOutDO extends BaseEntity {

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

    @TableField(value = "chukushijian")
    private LocalDateTime chukushijian;

    @TableField(value = "chukuquxiang")
    private String chukuquxiang;
}
