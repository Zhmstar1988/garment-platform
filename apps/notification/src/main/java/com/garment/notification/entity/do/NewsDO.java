package com.garment.notification.entity.do;

import com.baomidou.mybatisplus.annotation.TableName;
import com.garment.common.core.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("news")
public class NewsDO extends BaseEntity {
    private String title;
    private String content;
    private String author;
    private String category;
    private Integer views;
    private Integer status;
}
