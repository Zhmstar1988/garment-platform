package com.garment.order.service;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.order.entity.dto.OrderDTO;

public interface OrderService {
    R<PageResult<OrderDTO>> page(PageQuery query);
    R<OrderDTO> getById(Long id);
    R<Long> create(OrderDTO dto);
    R<Void> update(OrderDTO dto);
    R<Void> delete(Long id);

    /** 按订单编号查询（Feign） */
    R<OrderDTO> getByDingdanbianhao(String dingdanbianhao);

    /** 更新订单生产进度（Feign：发货状态更新） */
    R<Void> updateShengchanjindu(String dingdanbianhao, String shengchanjindu);
}
