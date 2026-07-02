package com.bbb.medical.record.controller;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.record.entity.Diagnosis;
import com.bbb.medical.record.service.DiagnosisService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "诊断管理")
@RestController
@RequestMapping("/api/diagnoses")
@RequiredArgsConstructor
public class DiagnosisController {

    private final DiagnosisService diagnosisService;

    @Operation(summary = "创建诊断")
    @PostMapping
    public Result<Diagnosis> create(@RequestBody Diagnosis diagnosis) {
        return Result.ok(diagnosisService.create(diagnosis));
    }

    @Operation(summary = "查询诊断详情")
    @GetMapping("/{id}")
    public Result<Diagnosis> getById(@PathVariable Long id) {
        return Result.ok(diagnosisService.getById(id));
    }

    @Operation(summary = "分页查询诊断")
    @GetMapping
    public Result<PageResult<Diagnosis>> page(@RequestParam(defaultValue = "1") long page,
                                              @RequestParam(defaultValue = "10") long size,
                                              @RequestParam(required = false) Long recordId) {
        return Result.ok(diagnosisService.page(page, size, recordId));
    }

    @Operation(summary = "更新诊断")
    @PutMapping("/{id}")
    public Result<Diagnosis> update(@PathVariable Long id, @RequestBody Diagnosis diagnosis) {
        return Result.ok(diagnosisService.update(id, diagnosis));
    }

    @Operation(summary = "删除诊断")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        diagnosisService.delete(id);
        return Result.ok();
    }

    @Operation(summary = "导出诊断列表")
    @GetMapping("/export")
    public Result<List<Diagnosis>> export(@RequestParam(required = false) Long recordId) {
        return Result.ok(diagnosisService.exportAll(recordId));
    }
}
