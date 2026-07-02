package com.bbb.medical.doctor.controller;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.doctor.entity.Doctor;
import com.bbb.medical.doctor.service.DoctorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "医生管理")
@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @Operation(summary = "创建医生")
    @PostMapping
    public Result<Doctor> create(@RequestBody Doctor doctor) {
        return Result.ok(doctorService.create(doctor));
    }

    @Operation(summary = "查询医生详情")
    @GetMapping("/{id}")
    public Result<Doctor> getById(@PathVariable Long id) {
        return Result.ok(doctorService.getById(id));
    }

    @Operation(summary = "分页查询医生")
    @GetMapping
    public Result<PageResult<Doctor>> page(@RequestParam(defaultValue = "1") long page,
                                           @RequestParam(defaultValue = "10") long size,
                                           @RequestParam(required = false) String keyword) {
        return Result.ok(doctorService.page(page, size, keyword));
    }

    @Operation(summary = "更新医生")
    @PutMapping("/{id}")
    public Result<Doctor> update(@PathVariable Long id, @RequestBody Doctor doctor) {
        return Result.ok(doctorService.update(id, doctor));
    }

    @Operation(summary = "删除医生")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        doctorService.delete(id);
        return Result.ok();
    }

    @Operation(summary = "导出医生列表")
    @GetMapping("/export")
    public Result<List<Doctor>> export(@RequestParam(required = false) String keyword) {
        return Result.ok(doctorService.exportAll(keyword));
    }
}
