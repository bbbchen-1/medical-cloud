package com.bbb.medical.patient.service;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.patient.entity.Patient;

import java.util.List;

public interface PatientService {

    Patient create(Patient patient);

    Patient getById(Long id);

    PageResult<Patient> page(long page, long size, String keyword);

    Patient update(Long id, Patient patient);

    void delete(Long id);

    List<Patient> exportAll(String keyword);
}
