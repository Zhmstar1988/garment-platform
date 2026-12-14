package com.garment.payroll.entity.do;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.garment.common.core.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 工资 DO - 映射原始 gongzi 表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("gongzi")
public class PayrollDO extends BaseEntity {

    @TableField(value = "gongzinianyue")
    private LocalDateTime gongzinianyue;

    @TableField(value = "jibengongzi")
    private Integer jibengongzi;

    @TableField(value = "jiangjin")
    private Integer jiangjin;

    @TableField(value = "fakuan")
    private Integer fakuan;

    @TableField(value = "yingfagongzi")
    private String yingfagongzi;

    @TableField(value = "jiesuanriqi")
    private LocalDateTime jiesuanriqi;

    @TableField(value = "zhanghao")
    private String zhanghao;

    @TableField(value = "xingming")
    private String xingming;
}
