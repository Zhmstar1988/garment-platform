package com.garment.payroll.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.garment.payroll.entity.do.PayrollDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PayrollMapper extends BaseMapper<PayrollDO> {}
