package com.garment.hr.controller;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.hr.entity.dto.RosterDTO;
import com.garment.hr.service.RosterService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rosters")
@RequiredArgsConstructor
@Tag(name = "人事排班")
public class RosterController {
    private final RosterService rosterService;

    @GetMapping public R<PageResult<RosterDTO>> page(PageQuery q) { return rosterService.page(q); }
    @GetMapping("/{id}") public R<RosterDTO> getById(@PathVariable Long id) { return rosterService.getById(id); }
    @PostMapping public R<Long> create(@Valid @RequestBody RosterDTO dto) { return rosterService.create(dto); }
    @PutMapping public R<Void> update(@Valid @RequestBody RosterDTO dto) { return rosterService.update(dto); }
    @DeleteMapping("/{id}") public R<Void> delete(@PathVariable Long id) { return rosterService.delete(id); }
}
