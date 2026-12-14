package com.garment.warehouse.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.garment.warehouse.entity.do.GarmentStockDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GarmentStockMapper extends BaseMapper<GarmentStockDO> {}
