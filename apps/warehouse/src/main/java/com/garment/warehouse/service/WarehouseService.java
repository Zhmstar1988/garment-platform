package com.garment.warehouse.service;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.warehouse.entity.dto.GarmentOutDTO;
import com.garment.warehouse.entity.dto.GarmentStockDTO;

public interface WarehouseService {
    R<PageResult<GarmentStockDTO>> stockPage(PageQuery q);
    R<PageResult<GarmentOutDTO>> outPage(PageQuery q);
    R<Long> createStock(GarmentStockDTO dto);
    R<Long> createOut(GarmentOutDTO dto);
    R<Void> updateStock(GarmentStockDTO dto);
    R<Void> deleteStock(Long id);
}
