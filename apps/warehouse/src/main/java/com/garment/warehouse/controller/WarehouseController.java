package com.garment.warehouse.controller;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.warehouse.entity.dto.GarmentOutDTO;
import com.garment.warehouse.entity.dto.GarmentStockDTO;
import com.garment.warehouse.service.WarehouseService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/warehouse")
@RequiredArgsConstructor
@Tag(name = "仓库管理")
public class WarehouseController {
    private final WarehouseService warehouseService;

    @GetMapping("/stocks") public R<PageResult<GarmentStockDTO>> stocks(PageQuery q) { return warehouseService.stockPage(q); }
    @PostMapping("/stocks") public R<Long> createStock(@Valid @RequestBody GarmentStockDTO dto) { return warehouseService.createStock(dto); }
    @PutMapping("/stocks") public R<Void> updateStock(@Valid @RequestBody GarmentStockDTO dto) { return warehouseService.updateStock(dto); }
    @DeleteMapping("/stocks/{id}") public R<Void> deleteStock(@PathVariable Long id) { return warehouseService.deleteStock(id); }

    @GetMapping("/out") public R<PageResult<GarmentOutDTO>> outPage(PageQuery q) { return warehouseService.outPage(q); }
    @PostMapping("/out") public R<Long> createOut(@Valid @RequestBody GarmentOutDTO dto) { return warehouseService.createOut(dto); }
}
