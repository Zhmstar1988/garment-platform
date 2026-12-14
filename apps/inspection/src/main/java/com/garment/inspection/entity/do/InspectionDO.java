package com.garment.inspection.entity.do;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.garment.common.core.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 成品检验 DO - 映射原始 chengpinjianyan 表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("chengpinjianyan")
public class InspectionDO extends BaseEntity {

    @TableField(value = "chengpinbianhao")
    private String chengpinbianhao;

    @TableField(value = "chengpinmingcheng")
    private String chengpinmingcheng;

    @TableField(value = "kuanshishifoufuheyangyi")
    private String kuanshishifoufuheyangyi;

    @TableField(value = "chicunguigefuheyaoqiu")
    private String chicunguigefuheyaoqiu;

    @TableField(value = "fengheshifouguizhengpingfu")
    private String fengheshifouguizhengpingfu;

    @TableField(value = "mianliaoshifouyouhuai")
    private String mianliaoshifouyouhuai;

    @TableField(value = "xiantoushifouxiujing")
    private String xiantoushifouxiujing;

    @TableField(value = "shifouhege")
    private String shifouhege;

    @TableField(value = "jianyanshijian")
    private LocalDateTime jianyanshijian;

    @TableField(value = "jianyanren")
    private String jianyanren;
}
