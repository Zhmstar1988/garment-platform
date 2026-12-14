package com.garment.warehouse.entity.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class GarmentOutDTO {
    private Long id;
    private String outNo;
    private Long orderId;
    private String garmentName;
    private Integer outQuantity;
    private LocalDateTime outTime;
    private String operator;
    private String destination;
    private String remark;
}
