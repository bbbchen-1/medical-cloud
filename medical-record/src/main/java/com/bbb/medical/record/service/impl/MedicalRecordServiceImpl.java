package com.bbb.medical.record.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.Result;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.record.client.DoctorClient;
import com.bbb.medical.record.client.PatientClient;
import com.bbb.medical.record.entity.MedicalRecord;
import com.bbb.medical.record.mapper.MedicalRecordMapper;
import com.bbb.medical.record.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordMapper medicalRecordMapper;
    private final PatientClient patientClient;
    private final DoctorClient doctorClient;

    @Override
    public MedicalRecord create(MedicalRecord record) {
        enrichFromRemote(record);
        medicalRecordMapper.insert(record);
        return record;
    }

    private void enrichFromRemote(MedicalRecord record) {
        Result<Map<String, Object>> patient = patientClient.getPatient(record.getPatientId());
        if (patient.getData() != null) {
            record.setPatientName(String.valueOf(patient.getData().get("name")));
        }
        Result<Map<String, Object>> doctor = doctorClient.getDoctor(record.getDoctorId());
        if (doctor.getData() != null) {
            record.setDoctorName(String.valueOf(doctor.getData().get("name")));
        }
    }

    @Override
    public MedicalRecord getById(Long id) {
        MedicalRecord record = medicalRecordMapper.selectById(id);
        if (record == null) {
            throw new BusinessException("病历不存在");
        }
        return record;
    }

    @Override
    public PageResult<MedicalRecord> page(long page, long size, Long patientId) {
        LambdaQueryWrapper<MedicalRecord> wrapper = new LambdaQueryWrapper<>();
        if (patientId != null) {
            wrapper.eq(MedicalRecord::getPatientId, patientId);
        }
        Page<MedicalRecord> result = medicalRecordMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    public MedicalRecord update(Long id, MedicalRecord record) {
        getById(id);
        record.setId(id);
        medicalRecordMapper.updateById(record);
        return record;
    }

    @Override
    public void delete(Long id) {
        if (medicalRecordMapper.selectById(id) == null) {
            throw new BusinessException("病历不存在");
        }
        medicalRecordMapper.deleteById(id);
    }

    @Override
    public List<MedicalRecord> exportAll(Long patientId) {
        LambdaQueryWrapper<MedicalRecord> wrapper = new LambdaQueryWrapper<>();
        if (patientId != null) {
            wrapper.eq(MedicalRecord::getPatientId, patientId);
        }
        return medicalRecordMapper.selectList(wrapper);
    }
}
