package com.garment.hr.service;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.hr.entity.dto.RosterDTO;

public interface RosterService {
    R<PageResult<RosterDTO>> page(PageQuery query);
    R<RosterDTO> getById(Long id);
    R<Long> create(RosterDTO dto);
    R<Void> update(RosterDTO dto);
    R<Void> delete(Long id);
}
