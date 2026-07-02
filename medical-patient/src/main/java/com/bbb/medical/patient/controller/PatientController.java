package com.bbb.medical.patient.controller;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.patient.entity.Patient;
import com.bbb.medical.patient.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "患者管理")
@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @Operation(summary = "创建患者")
    @PostMapping
    public Result<Patient> create(@RequestBody Patient patient) {
        return Result.ok(patientService.create(patient));
    }

    @Operation(summary = "查询患者详情")
    @GetMapping("/{id}")
    public Result<Patient> getById(@PathVariable Long id) {
        return Result.ok(patientService.getById(id));
    }

    @Operation(summary = "分页查询患者")
    @GetMapping
    public Result<PageResult<Patient>> page(@RequestParam(defaultValue = "1") long page,
                                            @RequestParam(defaultValue = "10") long size,
                                            @RequestParam(required = false) String keyword) {
        return Result.ok(patientService.page(page, size, keyword));
    }

    @Operation(summary = "更新患者")
    @PutMapping("/{id}")
    public Result<Patient> update(@PathVariable Long id, @RequestBody Patient patient) {
        return Result.ok(patientService.update(id, patient));
    }

    @Operation(summary = "删除患者")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        patientService.delete(id);
        return Result.ok();
    }

    @Operation(summary = "导出患者列表")
    @GetMapping("/export")
    public Result<List<Patient>> export(@RequestParam(required = false) String keyword) {
        return Result.ok(patientService.exportAll(keyword));
    }
}
