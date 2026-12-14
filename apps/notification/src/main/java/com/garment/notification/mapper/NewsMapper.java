package com.garment.notification.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.garment.notification.entity.do.NewsDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NewsMapper extends BaseMapper<NewsDO> {}
