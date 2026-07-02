package com.bbb.medical.appointment.controller;

import com.bbb.medical.appointment.entity.Appointment;
import com.bbb.medical.appointment.service.AppointmentService;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "预约管理")
@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @Operation(summary = "创建预约")
    @PostMapping
    public Result<Appointment> create(@RequestBody Appointment appointment) {
        return Result.ok(appointmentService.create(appointment));
    }

    @Operation(summary = "查询预约详情")
    @GetMapping("/{id}")
    public Result<Appointment> getById(@PathVariable Long id) {
        return Result.ok(appointmentService.getById(id));
    }

    @Operation(summary = "分页查询预约")
    @GetMapping
    public Result<PageResult<Appointment>> page(@RequestParam(defaultValue = "1") long page,
                                                @RequestParam(defaultValue = "10") long size,
                                                @RequestParam(required = false) Long patientId,
                                                @RequestParam(required = false) Long doctorId) {
        return Result.ok(appointmentService.page(page, size, patientId, doctorId));
    }

    @Operation(summary = "更新预约")
    @PutMapping("/{id}")
    public Result<Appointment> update(@PathVariable Long id, @RequestBody Appointment appointment) {
        return Result.ok(appointmentService.update(id, appointment));
    }

    @Operation(summary = "删除预约")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        appointmentService.delete(id);
        return Result.ok();
    }

    @Operation(summary = "导出预约列表")
    @GetMapping("/export")
    public Result<List<Appointment>> export(@RequestParam(required = false) Long patientId) {
        return Result.ok(appointmentService.exportAll(patientId));
    }
}
