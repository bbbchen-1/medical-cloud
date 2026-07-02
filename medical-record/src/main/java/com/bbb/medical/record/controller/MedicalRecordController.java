package com.bbb.medical.record.controller;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.record.entity.MedicalRecord;
import com.bbb.medical.record.service.MedicalRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "病历管理")
@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    @Operation(summary = "创建病历")
    @PostMapping
    public Result<MedicalRecord> create(@RequestBody MedicalRecord record) {
        return Result.ok(medicalRecordService.create(record));
    }

    @Operation(summary = "查询病历详情")
    @GetMapping("/{id}")
    public Result<MedicalRecord> getById(@PathVariable Long id) {
        return Result.ok(medicalRecordService.getById(id));
    }

    @Operation(summary = "分页查询病历")
    @GetMapping
    public Result<PageResult<MedicalRecord>> page(@RequestParam(defaultValue = "1") long page,
                                                  @RequestParam(defaultValue = "10") long size,
                                                  @RequestParam(required = false) Long patientId) {
        return Result.ok(medicalRecordService.page(page, size, patientId));
    }

    @Operation(summary = "更新病历")
    @PutMapping("/{id}")
    public Result<MedicalRecord> update(@PathVariable Long id, @RequestBody MedicalRecord record) {
        return Result.ok(medicalRecordService.update(id, record));
    }

    @Operation(summary = "删除病历")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        medicalRecordService.delete(id);
        return Result.ok();
    }

    @Operation(summary = "导出病历列表")
    @GetMapping("/export")
    public Result<List<MedicalRecord>> export(@RequestParam(required = false) Long patientId) {
        return Result.ok(medicalRecordService.exportAll(patientId));
    }
}
