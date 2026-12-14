package com.garment.payroll.service;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.payroll.entity.dto.PayrollDTO;

public interface PayrollService {
    R<PageResult<PayrollDTO>> page(PageQuery q);
    R<PayrollDTO> getById(Long id);
    R<Long> create(PayrollDTO dto);
    R<Void> update(PayrollDTO dto);
    R<Void> delete(Long id);
}
