package com.bbb.medical.pharmacy.controller;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.pharmacy.entity.Inventory;
import com.bbb.medical.pharmacy.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "库存管理")
@RestController
@RequestMapping("/api/inventories")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @Operation(summary = "创建库存")
    @PostMapping
    public Result<Inventory> create(@RequestBody Inventory inventory) {
        return Result.ok(inventoryService.create(inventory));
    }

    @Operation(summary = "查询库存详情")
    @GetMapping("/{id}")
    public Result<Inventory> getById(@PathVariable Long id) {
        return Result.ok(inventoryService.getById(id));
    }

    @Operation(summary = "分页查询库存")
    @GetMapping
    public Result<PageResult<Inventory>> page(@RequestParam(defaultValue = "1") long page,
                                              @RequestParam(defaultValue = "10") long size,
                                              @RequestParam(required = false) Long medicineId) {
        return Result.ok(inventoryService.page(page, size, medicineId));
    }

    @Operation(summary = "更新库存")
    @PutMapping("/{id}")
    public Result<Inventory> update(@PathVariable Long id, @RequestBody Inventory inventory) {
        return Result.ok(inventoryService.update(id, inventory));
    }

    @Operation(summary = "删除库存")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        inventoryService.delete(id);
        return Result.ok();
    }

    @Operation(summary = "导出库存列表")
    @GetMapping("/export")
    public Result<List<Inventory>> export(@RequestParam(required = false) Long medicineId) {
        return Result.ok(inventoryService.exportAll(medicineId));
    }
}
