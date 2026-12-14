package com.garment.auth.service;

import com.garment.auth.entity.dto.LoginDTO;
import com.garment.common.core.result.R;

/**
 * 认证服务接口
 */
public interface AuthService {
    R<String> login(LoginDTO dto);
    R<Void> logout(String token);
    R<Boolean> validate(String token);
}
