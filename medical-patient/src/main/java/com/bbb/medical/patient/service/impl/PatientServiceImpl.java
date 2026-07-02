package com.bbb.medical.patient.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.patient.entity.Patient;
import com.bbb.medical.patient.mapper.PatientMapper;
import com.bbb.medical.patient.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientMapper patientMapper;

    @Override
    @CacheEvict(value = "patient", allEntries = true)
    public Patient create(Patient patient) {
        patientMapper.insert(patient);
        return patient;
    }

    @Override
    @Cacheable(value = "patient", key = "#id")
    public Patient getById(Long id) {
        Patient patient = patientMapper.selectById(id);
        if (patient == null) {
            throw new BusinessException("患者不存在");
        }
        return patient;
    }

    @Override
    @Cacheable(value = "patient", key = "'page:' + #page + ':' + #size + ':' + (#keyword == null ? '' : #keyword)")
    public PageResult<Patient> page(long page, long size, String keyword) {
        LambdaQueryWrapper<Patient> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Patient::getName, keyword).or().like(Patient::getPhone, keyword);
        }
        Page<Patient> result = patientMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    @CacheEvict(value = "patient", allEntries = true)
    public Patient update(Long id, Patient patient) {
        getById(id);
        patient.setId(id);
        patientMapper.updateById(patient);
        return patient;
    }

    @Override
    @CacheEvict(value = "patient", allEntries = true)
    public void delete(Long id) {
        if (patientMapper.selectById(id) == null) {
            throw new BusinessException("患者不存在");
        }
        patientMapper.deleteById(id);
    }

    @Override
    public List<Patient> exportAll(String keyword) {
        LambdaQueryWrapper<Patient> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Patient::getName, keyword);
        }
        return patientMapper.selectList(wrapper);
    }
}
