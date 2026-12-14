package com.garment.attendance.controller;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.attendance.entity.dto.AttendanceDTO;
import com.garment.attendance.service.AttendanceService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/attendances")
@RequiredArgsConstructor
@Tag(name = "考勤管理")
public class AttendanceController {
    private final AttendanceService attendanceService;

    @GetMapping public R<PageResult<AttendanceDTO>> page(PageQuery q) { return attendanceService.page(q); }
    @GetMapping("/{id}") public R<AttendanceDTO> getById(@PathVariable Long id) { return attendanceService.getById(id); }
    @PostMapping public R<Long> create(@Valid @RequestBody AttendanceDTO dto) { return attendanceService.create(dto); }
    @PutMapping public R<Void> update(@Valid @RequestBody AttendanceDTO dto) { return attendanceService.update(dto); }
    @DeleteMapping("/{id}") public R<Void> delete(@PathVariable Long id) { return attendanceService.delete(id); }
}
