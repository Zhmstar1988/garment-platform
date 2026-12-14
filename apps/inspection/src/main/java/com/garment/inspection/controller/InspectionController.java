package com.garment.inspection.controller;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.inspection.entity.dto.InspectionDTO;
import com.garment.inspection.service.InspectionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/inspections", "/inspection"})
@RequiredArgsConstructor
@Tag(name = "成品检验")
public class InspectionController {

    private final InspectionService inspectionService;

    @GetMapping
    public R<PageResult<InspectionDTO>> page(PageQuery q) {
        return inspectionService.page(q);
    }

    @GetMapping("/{id}")
    public R<InspectionDTO> getById(@PathVariable Long id) {
        return inspectionService.getById(id);
    }

    @PostMapping
    public R<Long> create(@Valid @RequestBody InspectionDTO dto) {
        return inspectionService.create(dto);
    }

    @PutMapping
    public R<Void> update(@Valid @RequestBody InspectionDTO dto) {
        return inspectionService.update(dto);
    }

    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) {
        return inspectionService.delete(id);
    }

    // ==================== Feign 专用端点 ====================

    /**
     * 按成品编号查询（Feign: InspectionClient.findByChengpinbianhao）
     */
    @GetMapping("/chengpinbianhao/{chengpinbianhao}")
    public R<InspectionDTO> findByChengpinbianhao(@PathVariable String chengpinbianhao) {
        return inspectionService.findByChengpinbianhao(chengpinbianhao);
    }

    /**
     * 检查成品是否检验合格（Feign: InspectionClient.checkQualified）
     */
    @GetMapping("/check-qualified")
    public R<Boolean> checkQualified(@RequestParam String chengpinbianhao) {
        return inspectionService.checkQualified(chengpinbianhao);
    }
}
