package com.garment.inspection.service;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.inspection.entity.dto.InspectionDTO;

public interface InspectionService {
    R<PageResult<InspectionDTO>> page(PageQuery q);
    R<InspectionDTO> getById(Long id);
    R<Long> create(InspectionDTO dto);
    R<Void> update(InspectionDTO dto);
    R<Void> delete(Long id);

    /** 按成品编号查询（Feign 远程调用） */
    R<InspectionDTO> findByChengpinbianhao(String chengpinbianhao);

    /** 检查成品是否检验合格（Feign 远程调用） */
    R<Boolean> checkQualified(String chengpinbianhao);
}
