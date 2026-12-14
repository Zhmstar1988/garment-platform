package com.garment.order.controller;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.order.entity.dto.OrderDTO;
import com.garment.order.service.OrderService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/orders", "/order"})
@RequiredArgsConstructor
@Tag(name = "订单管理")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public R<PageResult<OrderDTO>> page(PageQuery q) {
        return orderService.page(q);
    }

    @GetMapping("/{id}")
    public R<OrderDTO> getById(@PathVariable Long id) {
        return orderService.getById(id);
    }

    @PostMapping
    public R<Long> create(@Valid @RequestBody OrderDTO dto) {
        return orderService.create(dto);
    }

    @PutMapping
    public R<Void> update(@Valid @RequestBody OrderDTO dto) {
        return orderService.update(dto);
    }

    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) {
        return orderService.delete(id);
    }

    // ==================== Feign 专用端点 ====================

    /**
     * 按订单编号查询（Feign: OrderClient.getByDingdanbianhao）
     */
    @GetMapping("/dingdanbianhao/{dingdanbianhao}")
    public R<OrderDTO> getByDingdanbianhao(@PathVariable String dingdanbianhao) {
        return orderService.getByDingdanbianhao(dingdanbianhao);
    }

    /**
     * 更新订单生产进度（Feign: OrderClient.updateShengchanjindu - 出库后更新发货状态）
     */
    @PutMapping("/update-shengchanjindu")
    public R<Void> updateShengchanjindu(@RequestParam String dingdanbianhao,
                                          @RequestParam String shengchanjindu) {
        return orderService.updateShengchanjindu(dingdanbianhao, shengchanjindu);
    }
}
