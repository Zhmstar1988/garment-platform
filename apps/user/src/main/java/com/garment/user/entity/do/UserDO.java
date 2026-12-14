package com.garment.user.entity.do;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.garment.common.core.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户 DO - 映射原始 yonghu 表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("yonghu")
public class UserDO extends BaseEntity {

    @TableField(value = "zhanghao")
    private String zhanghao;

    @TableField(value = "mima")
    private String mima;

    @TableField(value = "xingming")
    private String xingming;

    @TableField(value = "xingbie")
    private String xingbie;

    @TableField(value = "shouji")
    private String shouji;

    @TableField(value = "youxiang")
    private String youxiang;

    @TableField(value = "shenfenzheng")
    private String shenfenzheng;

    @TableField(value = "zhaopian")
    private String zhaopian;
}
