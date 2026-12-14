package com.garment.warehouse.entity.dto;

import lombok.Data;

@Data
public class GarmentStockDTO {
    private Long id;
    private String garmentName;
    private String styleNo;
    private String color;
    private String size;
    private Integer quantity;
    private String warehouseLoc;
    private String remark;
}
