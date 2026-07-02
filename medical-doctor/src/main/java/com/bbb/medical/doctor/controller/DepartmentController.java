package com.bbb.medical.doctor.controller;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.doctor.entity.Department;
import com.bbb.medical.doctor.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "科室管理")
@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @Operation(summary = "创建科室")
    @PostMapping
    public Result<Department> create(@RequestBody Department department) {
        return Result.ok(departmentService.create(department));
    }

    @Operation(summary = "查询科室详情")
    @GetMapping("/{id}")
    public Result<Department> getById(@PathVariable Long id) {
        return Result.ok(departmentService.getById(id));
    }

    @Operation(summary = "分页查询科室")
    @GetMapping
    public Result<PageResult<Department>> page(@RequestParam(defaultValue = "1") long page,
                                               @RequestParam(defaultValue = "10") long size,
                                               @RequestParam(required = false) String keyword) {
        return Result.ok(departmentService.page(page, size, keyword));
    }

    @Operation(summary = "更新科室")
    @PutMapping("/{id}")
    public Result<Department> update(@PathVariable Long id, @RequestBody Department department) {
        return Result.ok(departmentService.update(id, department));
    }

    @Operation(summary = "删除科室")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        departmentService.delete(id);
        return Result.ok();
    }

    @Operation(summary = "导出科室列表")
    @GetMapping("/export")
    public Result<List<Department>> export(@RequestParam(required = false) String keyword) {
        return Result.ok(departmentService.exportAll(keyword));
    }
}
