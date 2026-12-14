package com.garment.attendance.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.garment.attendance.entity.do.AttendanceDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AttendanceMapper extends BaseMapper<AttendanceDO> {}
