package com.bbb.medical.patient.service;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.patient.entity.Patient;
import com.bbb.medical.patient.mapper.PatientMapper;
import com.bbb.medical.patient.service.impl.PatientServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientMapper patientMapper;

    @InjectMocks
    private PatientServiceImpl patientService;

    @Test
    void getByIdSuccess() {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setName("张三");
        when(patientMapper.selectById(1L)).thenReturn(patient);

        Patient result = patientService.getById(1L);
        assertEquals("张三", result.getName());
    }

    @Test
    void getByIdNotFound() {
        when(patientMapper.selectById(99L)).thenReturn(null);
        assertThrows(BusinessException.class, () -> patientService.getById(99L));
    }

    @Test
    void createPatient() {
        Patient patient = new Patient();
        patient.setName("李四");
        when(patientMapper.insert(any())).thenReturn(1);
        Patient result = patientService.create(patient);
        assertEquals("李四", result.getName());
        verify(patientMapper).insert(any());
    }
}
