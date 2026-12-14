package com.garment.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.garment.order.entity.do.OrderDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<OrderDO> {}
