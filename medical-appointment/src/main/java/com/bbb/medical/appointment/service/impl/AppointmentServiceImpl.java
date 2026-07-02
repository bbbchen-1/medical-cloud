package com.bbb.medical.appointment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.appointment.client.DoctorClient;
import com.bbb.medical.appointment.client.PatientClient;
import com.bbb.medical.appointment.config.AppointmentProperties;
import com.bbb.medical.appointment.entity.Appointment;
import com.bbb.medical.appointment.mapper.AppointmentMapper;
import com.bbb.medical.appointment.service.AppointmentService;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.common.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentMapper appointmentMapper;
    private final PatientClient patientClient;
    private final DoctorClient doctorClient;
    private final AppointmentProperties appointmentProperties;

    @Override
    public Appointment create(Appointment appointment) {
        validateDailyLimit();
        enrichFromRemote(appointment);
        appointmentMapper.insert(appointment);
        return appointment;
    }

    private void validateDailyLimit() {
        LocalDateTime start = LocalDate.now().atStartOfDay();
        LocalDateTime end = LocalDate.now().atTime(LocalTime.MAX);
        Long count = appointmentMapper.selectCount(new LambdaQueryWrapper<Appointment>()
                .between(Appointment::getCreateTime, start, end));
        if (count >= appointmentProperties.getMaxDaily()) {
            throw new BusinessException("今日预约已达上限: " + appointmentProperties.getMaxDaily());
        }
    }

    private void enrichFromRemote(Appointment appointment) {
        Result<Map<String, Object>> patientResult = patientClient.getPatient(appointment.getPatientId());
        if (patientResult.getData() != null) {
            appointment.setPatientName(String.valueOf(patientResult.getData().get("name")));
        }
        Result<Map<String, Object>> doctorResult = doctorClient.getDoctor(appointment.getDoctorId());
        if (doctorResult.getData() != null) {
            appointment.setDoctorName(String.valueOf(doctorResult.getData().get("name")));
        }
    }

    @Override
    public Appointment getById(Long id) {
        Appointment appointment = appointmentMapper.selectById(id);
        if (appointment == null) {
            throw new BusinessException("预约不存在");
        }
        return appointment;
    }

    @Override
    public PageResult<Appointment> page(long page, long size, Long patientId, Long doctorId) {
        LambdaQueryWrapper<Appointment> wrapper = new LambdaQueryWrapper<>();
        if (patientId != null) {
            wrapper.eq(Appointment::getPatientId, patientId);
        }
        if (doctorId != null) {
            wrapper.eq(Appointment::getDoctorId, doctorId);
        }
        Page<Appointment> result = appointmentMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    public Appointment update(Long id, Appointment appointment) {
        getById(id);
        appointment.setId(id);
        appointmentMapper.updateById(appointment);
        return appointment;
    }

    @Override
    public void delete(Long id) {
        if (appointmentMapper.selectById(id) == null) {
            throw new BusinessException("预约不存在");
        }
        appointmentMapper.deleteById(id);
    }

    @Override
    public List<Appointment> exportAll(Long patientId) {
        LambdaQueryWrapper<Appointment> wrapper = new LambdaQueryWrapper<>();
        if (patientId != null) {
            wrapper.eq(Appointment::getPatientId, patientId);
        }
        return appointmentMapper.selectList(wrapper);
    }
}
