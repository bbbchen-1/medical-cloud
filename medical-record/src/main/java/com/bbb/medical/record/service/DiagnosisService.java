package com.bbb.medical.record.service;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.record.entity.Diagnosis;

import java.util.List;

public interface DiagnosisService {

    Diagnosis create(Diagnosis diagnosis);

    Diagnosis getById(Long id);

    PageResult<Diagnosis> page(long page, long size, Long recordId);

    Diagnosis update(Long id, Diagnosis diagnosis);

    void delete(Long id);

    List<Diagnosis> exportAll(Long recordId);
}
