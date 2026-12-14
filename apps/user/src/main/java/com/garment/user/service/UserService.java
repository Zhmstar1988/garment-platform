package com.garment.user.service;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.user.entity.dto.UserDTO;

public interface UserService {
    R<PageResult<UserDTO>> page(PageQuery query);
    R<UserDTO> getById(Long id);
    R<Long> create(UserDTO dto);
    R<Void> update(UserDTO dto);
    R<Void> delete(Long id);
}
