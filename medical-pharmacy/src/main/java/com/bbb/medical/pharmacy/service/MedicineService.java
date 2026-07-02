package com.bbb.medical.pharmacy.service;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.pharmacy.entity.Medicine;

import java.util.List;

public interface MedicineService {

    Medicine create(Medicine medicine);

    Medicine getById(Long id);

    PageResult<Medicine> page(long page, long size, String keyword);

    Medicine update(Long id, Medicine medicine);

    void delete(Long id);

    List<Medicine> exportAll(String keyword);
}
