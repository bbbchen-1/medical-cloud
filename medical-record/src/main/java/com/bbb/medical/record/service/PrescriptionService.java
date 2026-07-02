package com.bbb.medical.record.service;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.record.entity.Prescription;

import java.util.List;

public interface PrescriptionService {

    Prescription create(Prescription prescription);

    Prescription getById(Long id);

    PageResult<Prescription> page(long page, long size, Long recordId);

    Prescription update(Long id, Prescription prescription);

    void delete(Long id);

    List<Prescription> exportAll(Long recordId);
}
