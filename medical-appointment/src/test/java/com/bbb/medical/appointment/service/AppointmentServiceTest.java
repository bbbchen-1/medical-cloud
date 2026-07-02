package com.bbb.medical.appointment.service;

import com.bbb.medical.appointment.client.DoctorClient;
import com.bbb.medical.appointment.client.PatientClient;
import com.bbb.medical.appointment.config.AppointmentProperties;
import com.bbb.medical.appointment.entity.Appointment;
import com.bbb.medical.appointment.mapper.AppointmentMapper;
import com.bbb.medical.appointment.service.impl.AppointmentServiceImpl;
import com.bbb.medical.common.Result;
import com.bbb.medical.common.exception.BusinessException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {

    @Mock
    private AppointmentMapper appointmentMapper;
    @Mock
    private PatientClient patientClient;
    @Mock
    private DoctorClient doctorClient;
    @Mock
    private AppointmentProperties appointmentProperties;

    @InjectMocks
    private AppointmentServiceImpl appointmentService;

    @Test
    void createSuccess() {
        when(appointmentProperties.getMaxDaily()).thenReturn(50);
        when(appointmentMapper.selectCount(any())).thenReturn(0L);
        when(patientClient.getPatient(1L)).thenReturn(Result.ok(Map.of("name", "张三")));
        when(doctorClient.getDoctor(1L)).thenReturn(Result.ok(Map.of("name", "李医生")));
        when(appointmentMapper.insert(any())).thenReturn(1);

        Appointment appointment = new Appointment();
        appointment.setPatientId(1L);
        appointment.setDoctorId(1L);
        Appointment result = appointmentService.create(appointment);
        assertEquals("张三", result.getPatientName());
        assertEquals("李医生", result.getDoctorName());
    }

    @Test
    void createExceedsDailyLimit() {
        when(appointmentProperties.getMaxDaily()).thenReturn(10);
        when(appointmentMapper.selectCount(any())).thenReturn(10L);

        Appointment appointment = new Appointment();
        appointment.setPatientId(1L);
        appointment.setDoctorId(1L);
        assertThrows(BusinessException.class, () -> appointmentService.create(appointment));
    }

    @Test
    void getByIdNotFound() {
        when(appointmentMapper.selectById(99L)).thenReturn(null);
        assertThrows(BusinessException.class, () -> appointmentService.getById(99L));
    }
}
