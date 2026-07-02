package com.bbb.medical.auth.controller;

import com.bbb.medical.auth.entity.Role;
import com.bbb.medical.auth.service.RoleService;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "角色管理")
@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @Operation(summary = "创建角色")
    @PostMapping
    public Result<Role> create(@RequestBody Role role) {
        return Result.ok(roleService.create(role));
    }

    @Operation(summary = "查询角色详情")
    @GetMapping("/{id}")
    public Result<Role> getById(@PathVariable Long id) {
        return Result.ok(roleService.getById(id));
    }

    @Operation(summary = "分页查询角色")
    @GetMapping
    public Result<PageResult<Role>> page(@RequestParam(defaultValue = "1") long page,
                                         @RequestParam(defaultValue = "10") long size,
                                         @RequestParam(required = false) String keyword) {
        return Result.ok(roleService.page(page, size, keyword));
    }

    @Operation(summary = "更新角色")
    @PutMapping("/{id}")
    public Result<Role> update(@PathVariable Long id, @RequestBody Role role) {
        return Result.ok(roleService.update(id, role));
    }

    @Operation(summary = "删除角色")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        roleService.delete(id);
        return Result.ok();
    }
}
