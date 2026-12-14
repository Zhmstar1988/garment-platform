package com.garment.user.entity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 32)
    private String username;
    @Size(max = 64)
    private String realName;
    private String phone;
    private String email;
    private String role;
    private Integer status;
}
