package com.garment.auth.controller;

import com.garment.auth.entity.dto.LoginDTO;
import com.garment.auth.service.AuthService;
import com.garment.common.core.result.R;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "认证授权")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "用户登录")
    public R<String> login(@Valid @RequestBody LoginDTO dto) {
        return authService.login(dto);
    }

    @PostMapping("/logout")
    @Operation(summary = "用户登出")
    public R<Void> logout(@RequestHeader(value = "Authorization", required = false) String token) {
        return authService.logout(token);
    }

    @GetMapping("/validate")
    @Operation(summary = "验证 Token")
    public R<Boolean> validate(@RequestParam String token) {
        return authService.validate(token);
    }
}
