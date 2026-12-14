package com.garment.payroll.controller;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.payroll.entity.dto.PayrollDTO;
import com.garment.payroll.service.PayrollService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payrolls")
@RequiredArgsConstructor
@Tag(name = "工资管理")
public class PayrollController {
    private final PayrollService payrollService;

    @GetMapping public R<PageResult<PayrollDTO>> page(PageQuery q) { return payrollService.page(q); }
    @GetMapping("/{id}") public R<PayrollDTO> getById(@PathVariable Long id) { return payrollService.getById(id); }
    @PostMapping public R<Long> create(@Valid @RequestBody PayrollDTO dto) { return payrollService.create(dto); }
    @PutMapping public R<Void> update(@Valid @RequestBody PayrollDTO dto) { return payrollService.update(dto); }
    @DeleteMapping("/{id}") public R<Void> delete(@PathVariable Long id) { return payrollService.delete(id); }
}
