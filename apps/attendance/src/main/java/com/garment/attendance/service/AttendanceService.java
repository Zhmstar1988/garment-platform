package com.garment.attendance.service;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.attendance.entity.dto.AttendanceDTO;

public interface AttendanceService {
    R<PageResult<AttendanceDTO>> page(PageQuery q);
    R<AttendanceDTO> getById(Long id);
    R<Long> create(AttendanceDTO dto);
    R<Void> update(AttendanceDTO dto);
    R<Void> delete(Long id);
}
