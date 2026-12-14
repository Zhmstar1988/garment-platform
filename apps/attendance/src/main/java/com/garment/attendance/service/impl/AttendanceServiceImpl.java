package com.garment.attendance.service.impl;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.attendance.entity.dto.AttendanceDTO;
import com.garment.attendance.service.AttendanceService;
import org.springframework.stereotype.Service;

@Service
public class AttendanceServiceImpl implements AttendanceService {
    @Override public R<PageResult<AttendanceDTO>> page(PageQuery q) { return R.ok(new PageResult<>(0, q.getPageNum(), q.getPageSize(), java.util.Collections.emptyList())); }
    @Override public R<AttendanceDTO> getById(Long id) { return R.ok(); }
    @Override public R<Long> create(AttendanceDTO dto) { return R.ok(1L); }
    @Override public R<Void> update(AttendanceDTO dto) { return R.ok(); }
    @Override public R<Void> delete(Long id) { return R.ok(); }
}
