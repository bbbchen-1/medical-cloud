package com.bbb.medical.record.service;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.record.entity.MedicalRecord;

import java.util.List;

public interface MedicalRecordService {

    MedicalRecord create(MedicalRecord record);

    MedicalRecord getById(Long id);

    PageResult<MedicalRecord> page(long page, long size, Long patientId);

    MedicalRecord update(Long id, MedicalRecord record);

    void delete(Long id);

    List<MedicalRecord> exportAll(Long patientId);
}
