package com.garment.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.garment.user.entity.do.UserDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<UserDO> {}
