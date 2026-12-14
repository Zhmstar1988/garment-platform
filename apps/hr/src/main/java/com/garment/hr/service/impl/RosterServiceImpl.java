package com.garment.hr.service.impl;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.hr.entity.dto.RosterDTO;
import com.garment.hr.service.RosterService;
import org.springframework.stereotype.Service;

@Service
public class RosterServiceImpl implements RosterService {
    @Override public R<PageResult<RosterDTO>> page(PageQuery q) { return R.ok(new PageResult<>(0, q.getPageNum(), q.getPageSize(), java.util.Collections.emptyList())); }
    @Override public R<RosterDTO> getById(Long id) { return R.ok(); }
    @Override public R<Long> create(RosterDTO dto) { return R.ok(1L); }
    @Override public R<Void> update(RosterDTO dto) { return R.ok(); }
    @Override public R<Void> delete(Long id) { return R.ok(); }
}
