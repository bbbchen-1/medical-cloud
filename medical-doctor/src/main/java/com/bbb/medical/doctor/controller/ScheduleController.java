package com.bbb.medical.doctor.controller;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.doctor.entity.Schedule;
import com.bbb.medical.doctor.service.ScheduleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "排班管理")
@RestController
@RequestMapping("/api/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @Operation(summary = "创建排班")
    @PostMapping
    public Result<Schedule> create(@RequestBody Schedule schedule) {
        return Result.ok(scheduleService.create(schedule));
    }

    @Operation(summary = "查询排班详情")
    @GetMapping("/{id}")
    public Result<Schedule> getById(@PathVariable Long id) {
        return Result.ok(scheduleService.getById(id));
    }

    @Operation(summary = "分页查询排班")
    @GetMapping
    public Result<PageResult<Schedule>> page(@RequestParam(defaultValue = "1") long page,
                                             @RequestParam(defaultValue = "10") long size,
                                             @RequestParam(required = false) Long doctorId) {
        return Result.ok(scheduleService.page(page, size, doctorId));
    }

    @Operation(summary = "更新排班")
    @PutMapping("/{id}")
    public Result<Schedule> update(@PathVariable Long id, @RequestBody Schedule schedule) {
        return Result.ok(scheduleService.update(id, schedule));
    }

    @Operation(summary = "删除排班")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        scheduleService.delete(id);
        return Result.ok();
    }

    @Operation(summary = "导出排班列表")
    @GetMapping("/export")
    public Result<List<Schedule>> export(@RequestParam(required = false) Long doctorId) {
        return Result.ok(scheduleService.exportAll(doctorId));
    }
}
