package com.garment.inspection.entity.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 成品检验 DTO - 对应原始 chengpinjianyan 表
 */
@Data
public class InspectionDTO {
    private Long id;
    private String chengpinbianhao;
    private String chengpinmingcheng;
    private String kuanshishifoufuheyangyi;
    private String chicunguigefuheyaoqiu;
    private String fengheshifouguizhengpingfu;
    private String mianliaoshifouyouhuai;
    private String xiantoushifouxiujing;
    private String shifouhege;  // "合格" / "不合格"
    private LocalDateTime jianyanshijian;
    private String jianyanren;
}
