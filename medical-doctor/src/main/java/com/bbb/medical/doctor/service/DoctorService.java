package com.bbb.medical.doctor.service;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.doctor.entity.Doctor;

import java.util.List;

public interface DoctorService {

    Doctor create(Doctor doctor);

    Doctor getById(Long id);

    PageResult<Doctor> page(long page, long size, String keyword);

    Doctor update(Long id, Doctor doctor);

    void delete(Long id);

    List<Doctor> exportAll(String keyword);
}
