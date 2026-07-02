package com.bbb.medical.doctor.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.doctor.entity.Doctor;
import com.bbb.medical.doctor.mapper.DoctorMapper;
import com.bbb.medical.doctor.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorMapper doctorMapper;

    @Override
    @CacheEvict(value = "doctor", allEntries = true)
    public Doctor create(Doctor doctor) {
        doctorMapper.insert(doctor);
        return doctor;
    }

    @Override
    @Cacheable(value = "doctor", key = "#id")
    public Doctor getById(Long id) {
        Doctor doctor = doctorMapper.selectById(id);
        if (doctor == null) {
            throw new BusinessException("医生不存在");
        }
        return doctor;
    }

    @Override
    @Cacheable(value = "doctor", key = "'page:' + #page + ':' + #size + ':' + (#keyword == null ? '' : #keyword)")
    public PageResult<Doctor> page(long page, long size, String keyword) {
        LambdaQueryWrapper<Doctor> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Doctor::getName, keyword).or().like(Doctor::getSpecialty, keyword);
        }
        Page<Doctor> result = doctorMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    @CacheEvict(value = "doctor", allEntries = true)
    public Doctor update(Long id, Doctor doctor) {
        getById(id);
        doctor.setId(id);
        doctorMapper.updateById(doctor);
        return doctor;
    }

    @Override
    @CacheEvict(value = "doctor", allEntries = true)
    public void delete(Long id) {
        if (doctorMapper.selectById(id) == null) {
            throw new BusinessException("医生不存在");
        }
        doctorMapper.deleteById(id);
    }

    @Override
    public List<Doctor> exportAll(String keyword) {
        LambdaQueryWrapper<Doctor> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Doctor::getName, keyword);
        }
        return doctorMapper.selectList(wrapper);
    }
}
