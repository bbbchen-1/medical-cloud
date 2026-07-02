package com.bbb.medical.record.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.record.client.PharmacyClient;
import com.bbb.medical.record.entity.Prescription;
import com.bbb.medical.record.mapper.PrescriptionMapper;
import com.bbb.medical.record.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionMapper prescriptionMapper;
    private final PharmacyClient pharmacyClient;

    @Override
    public Prescription create(Prescription prescription) {
        Result<Map<String, Object>> medicine = pharmacyClient.getMedicine(prescription.getMedicineId());
        if (medicine.getData() != null) {
            prescription.setMedicineName(String.valueOf(medicine.getData().get("name")));
        }
        prescriptionMapper.insert(prescription);
        return prescription;
    }

    @Override
    public Prescription getById(Long id) {
        Prescription prescription = prescriptionMapper.selectById(id);
        if (prescription == null) {
            throw new BusinessException("处方不存在");
        }
        return prescription;
    }

    @Override
    public PageResult<Prescription> page(long page, long size, Long recordId) {
        LambdaQueryWrapper<Prescription> wrapper = new LambdaQueryWrapper<>();
        if (recordId != null) {
            wrapper.eq(Prescription::getRecordId, recordId);
        }
        Page<Prescription> result = prescriptionMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    public Prescription update(Long id, Prescription prescription) {
        getById(id);
        prescription.setId(id);
        prescriptionMapper.updateById(prescription);
        return prescription;
    }

    @Override
    public void delete(Long id) {
        if (prescriptionMapper.selectById(id) == null) {
            throw new BusinessException("处方不存在");
        }
        prescriptionMapper.deleteById(id);
    }

    @Override
    public List<Prescription> exportAll(Long recordId) {
        LambdaQueryWrapper<Prescription> wrapper = new LambdaQueryWrapper<>();
        if (recordId != null) {
            wrapper.eq(Prescription::getRecordId, recordId);
        }
        return prescriptionMapper.selectList(wrapper);
    }
}
