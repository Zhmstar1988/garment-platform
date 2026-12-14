package com.garment.user.service.impl;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.user.entity.dto.UserDTO;
import com.garment.user.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Override public R<PageResult<UserDTO>> page(PageQuery q) { return R.ok(new PageResult<>(0, q.getPageNum(), q.getPageSize(), java.util.Collections.emptyList())); }
    @Override public R<UserDTO> getById(Long id) { return R.ok(); }
    @Override public R<Long> create(UserDTO dto) { return R.ok(1L); }
    @Override public R<Void> update(UserDTO dto) { return R.ok(); }
    @Override public R<Void> delete(Long id) { return R.ok(); }
}
