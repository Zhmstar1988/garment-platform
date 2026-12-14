package com.garment.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.garment.common.core.exception.BusinessException;
import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.order.entity.do.OrderDO;
import com.garment.order.entity.dto.OrderDTO;
import com.garment.order.mapper.OrderMapper;
import com.garment.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;

    @Override
    public R<PageResult<OrderDTO>> page(PageQuery q) {
        Page<OrderDO> page = new Page<>(q.getPageNum(), q.getPageSize());
        IPage<OrderDO> result = orderMapper.selectPage(page, new LambdaQueryWrapper<>());
        List<OrderDTO> records = result.getRecords().stream().map(this::toDTO).collect(Collectors.toList());
        return R.ok(new PageResult<>(result.getTotal(), q.getPageNum(), q.getPageSize(), records));
    }

    @Override
    public R<OrderDTO> getById(Long id) {
        OrderDO entity = orderMapper.selectById(id);
        return entity != null ? R.ok(toDTO(entity)) : R.ok();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public R<Long> create(OrderDTO dto) {
        // 订单编号唯一性校验
        Long count = orderMapper.selectCount(
                new LambdaQueryWrapper<OrderDO>().eq(OrderDO::getDingdanbianhao, dto.getDingdanbianhao())
        );
        if (count > 0) {
            throw new BusinessException("订单编号已存在: " + dto.getDingdanbianhao());
        }
        OrderDO entity = new OrderDO();
        entity.setDingdanbianhao(dto.getDingdanbianhao());
        entity.setKehuxingming(dto.getKehuxingming());
        entity.setLianxidianhua(dto.getLianxidianhua());
        entity.setShengchanwupin(dto.getShengchanwupin());
        entity.setShengchanshuliang(dto.getShengchanshuliang());
        entity.setShengchanyuanliao(dto.getShengchanyuanliao());
        entity.setXiadanshijian(dto.getXiadanshijian() != null ? dto.getXiadanshijian() : LocalDateTime.now());
        entity.setShengchanjindu(dto.getShengchanjindu() != null ? dto.getShengchanjindu() : "0");
        orderMapper.insert(entity);
        return R.ok(entity.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public R<Void> update(OrderDTO dto) {
        OrderDO entity = orderMapper.selectById(dto.getId());
        if (entity == null) {
            throw new BusinessException("订单不存在: " + dto.getId());
        }
        if (dto.getKehuxingming() != null) entity.setKehuxingming(dto.getKehuxingming());
        if (dto.getLianxidianhua() != null) entity.setLianxidianhua(dto.getLianxidianhua());
        if (dto.getShengchanjindu() != null) entity.setShengchanjindu(dto.getShengchanjindu());
        orderMapper.updateById(entity);
        return R.ok();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public R<Void> delete(Long id) {
        orderMapper.deleteById(id);
        return R.ok();
    }

    @Override
    public R<OrderDTO> getByDingdanbianhao(String dingdanbianhao) {
        OrderDO entity = orderMapper.selectOne(
                new LambdaQueryWrapper<OrderDO>()
                        .eq(OrderDO::getDingdanbianhao, dingdanbianhao)
                        .last("LIMIT 1")
        );
        return entity != null ? R.ok(toDTO(entity)) : R.ok();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public R<Void> updateShengchanjindu(String dingdanbianhao, String shengchanjindu) {
        OrderDO entity = orderMapper.selectOne(
                new LambdaQueryWrapper<OrderDO>()
                        .eq(OrderDO::getDingdanbianhao, dingdanbianhao)
                        .last("LIMIT 1")
        );
        if (entity == null) {
            return R.fail(404, "订单不存在: " + dingdanbianhao);
        }
        entity.setShengchanjindu(shengchanjindu);
        orderMapper.updateById(entity);
        return R.ok();
    }

    private OrderDTO toDTO(OrderDO o) {
        OrderDTO d = new OrderDTO();
        d.setId(o.getId());
        d.setDingdanbianhao(o.getDingdanbianhao());
        d.setKehuxingming(o.getKehuxingming());
        d.setLianxidianhua(o.getLianxidianhua());
        d.setShengchanwupin(o.getShengchanwupin());
        d.setShengchanshuliang(o.getShengchanshuliang());
        d.setShengchanyuanliao(o.getShengchanyuanliao());
        d.setXiadanshijian(o.getXiadanshijian());
        d.setShengchanjindu(o.getShengchanjindu());
        return d;
    }
}
