package com.garment.inspection.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.garment.inspection.entity.do.InspectionDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface InspectionMapper extends BaseMapper<InspectionDO> {}
