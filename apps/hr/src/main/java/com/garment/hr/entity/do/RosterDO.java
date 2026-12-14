package com.garment.hr.entity.do;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.garment.common.core.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 人事安排 DO - 映射原始 renshianpai 表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("renshianpai")
public class RosterDO extends BaseEntity {

    @TableField(value = "zhiwei")
    private String zhiwei;

    @TableField(value = "bumen")
    private String bumen;

    @TableField(value = "xingming")
    private String xingming;

    @TableField(value = "zhaopian")
    private String zhaopian;

    @TableField(value = "renzhishijian")
    private String renzhishijian;

    @TableField(value = "beizhu")
    private String beizhu;
}
