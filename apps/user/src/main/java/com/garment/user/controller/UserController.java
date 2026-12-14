package com.garment.user.controller;

import com.garment.common.core.page.PageQuery;
import com.garment.common.core.page.PageResult;
import com.garment.common.core.result.R;
import com.garment.user.entity.dto.UserDTO;
import com.garment.user.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "用户管理")
public class UserController {
    private final UserService userService;

    @GetMapping
    public R<PageResult<UserDTO>> page(PageQuery query) { return userService.page(query); }

    @GetMapping("/{id}")
    public R<UserDTO> getById(@PathVariable Long id) { return userService.getById(id); }

    @PostMapping
    public R<Long> create(@Valid @RequestBody UserDTO dto) { return userService.create(dto); }

    @PutMapping
    public R<Void> update(@Valid @RequestBody UserDTO dto) { return userService.update(dto); }

    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) { return userService.delete(id); }
}
