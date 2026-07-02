package com.bbb.medical.pharmacy.controller;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.pharmacy.entity.Medicine;
import com.bbb.medical.pharmacy.service.MedicineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "药品管理")
@RestController
@RequestMapping("/api/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService medicineService;

    @Operation(summary = "创建药品")
    @PostMapping
    public Result<Medicine> create(@RequestBody Medicine medicine) {
        return Result.ok(medicineService.create(medicine));
    }

    @Operation(summary = "查询药品详情")
    @GetMapping("/{id}")
    public Result<Medicine> getById(@PathVariable Long id) {
        return Result.ok(medicineService.getById(id));
    }

    @Operation(summary = "分页查询药品")
    @GetMapping
    public Result<PageResult<Medicine>> page(@RequestParam(defaultValue = "1") long page,
                                             @RequestParam(defaultValue = "10") long size,
                                             @RequestParam(required = false) String keyword) {
        return Result.ok(medicineService.page(page, size, keyword));
    }

    @Operation(summary = "更新药品")
    @PutMapping("/{id}")
    public Result<Medicine> update(@PathVariable Long id, @RequestBody Medicine medicine) {
        return Result.ok(medicineService.update(id, medicine));
    }

    @Operation(summary = "删除药品")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        medicineService.delete(id);
        return Result.ok();
    }

    @Operation(summary = "导出药品列表")
    @GetMapping("/export")
    public Result<List<Medicine>> export(@RequestParam(required = false) String keyword) {
        return Result.ok(medicineService.exportAll(keyword));
    }
}
