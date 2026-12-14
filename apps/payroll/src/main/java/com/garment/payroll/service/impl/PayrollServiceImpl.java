package com.garment.payroll.service.impl;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.payroll.entity.dto.PayrollDTO;
import com.garment.payroll.service.PayrollService;
import org.springframework.stereotype.Service;

@Service
public class PayrollServiceImpl implements PayrollService {
    @Override public R<PageResult<PayrollDTO>> page(PageQuery q) { return R.ok(new PageResult<>(0, q.getPageNum(), q.getPageSize(), java.util.Collections.emptyList())); }
    @Override public R<PayrollDTO> getById(Long id) { return R.ok(); }
    @Override public R<Long> create(PayrollDTO dto) { return R.ok(1L); }
    @Override public R<Void> update(PayrollDTO dto) { return R.ok(); }
    @Override public R<Void> delete(Long id) { return R.ok(); }
}
