package com.garment.auth.service.impl;

import com.garment.auth.entity.dto.LoginDTO;
import com.garment.auth.service.AuthService;
import com.garment.common.core.result.R;
import org.springframework.stereotype.Service;

/**
 * 认证服务实现（骨架）
 */
@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public R<String> login(LoginDTO dto) {
        return R.ok("mock-token-for-" + dto.getUsername());
    }

    @Override
    public R<Void> logout(String token) {
        return R.ok();
    }

    @Override
    public R<Boolean> validate(String token) {
        return R.ok(true);
    }
}
