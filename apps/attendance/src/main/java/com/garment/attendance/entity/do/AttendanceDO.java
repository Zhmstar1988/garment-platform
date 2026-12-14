package com.garment.attendance.entity.do;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.garment.common.core.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 考勤 DO - 映射原始 kaoqin 表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("kaoqin")
public class AttendanceDO extends BaseEntity {

    @TableField(value = "zhanghao")
    private String zhanghao;

    @TableField(value = "xingming")
    private String xingming;

    @TableField(value = "kaoqinleixing")
    private String kaoqinleixing;

    @TableField(value = "dakashijian")
    private LocalDateTime dakashijian;

    @TableField(value = "sfsh")
    private String sfsh;

    @TableField(value = "shhf")
    private String shhf;

    @TableField(value = "longitude")
    private Float longitude;

    @TableField(value = "latitude")
    private Float latitude;

    @TableField(value = "fulladdress")
    private String fulladdress;
}
