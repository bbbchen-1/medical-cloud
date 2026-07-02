package com.bbb.medical.record.controller;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.record.entity.Prescription;
import com.bbb.medical.record.service.PrescriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "处方管理")
@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @Operation(summary = "创建处方")
    @PostMapping
    public Result<Prescription> create(@RequestBody Prescription prescription) {
        return Result.ok(prescriptionService.create(prescription));
    }

    @Operation(summary = "查询处方详情")
    @GetMapping("/{id}")
    public Result<Prescription> getById(@PathVariable Long id) {
        return Result.ok(prescriptionService.getById(id));
    }

    @Operation(summary = "分页查询处方")
    @GetMapping
    public Result<PageResult<Prescription>> page(@RequestParam(defaultValue = "1") long page,
                                                 @RequestParam(defaultValue = "10") long size,
                                                 @RequestParam(required = false) Long recordId) {
        return Result.ok(prescriptionService.page(page, size, recordId));
    }

    @Operation(summary = "更新处方")
    @PutMapping("/{id}")
    public Result<Prescription> update(@PathVariable Long id, @RequestBody Prescription prescription) {
        return Result.ok(prescriptionService.update(id, prescription));
    }

    @Operation(summary = "删除处方")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        prescriptionService.delete(id);
        return Result.ok();
    }

    @Operation(summary = "导出处方列表")
    @GetMapping("/export")
    public Result<List<Prescription>> export(@RequestParam(required = false) Long recordId) {
        return Result.ok(prescriptionService.exportAll(recordId));
    }
}
