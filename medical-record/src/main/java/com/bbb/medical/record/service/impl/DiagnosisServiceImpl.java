package com.bbb.medical.record.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.record.entity.Diagnosis;
import com.bbb.medical.record.mapper.DiagnosisMapper;
import com.bbb.medical.record.service.DiagnosisService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DiagnosisServiceImpl implements DiagnosisService {

    private final DiagnosisMapper diagnosisMapper;

    @Override
    public Diagnosis create(Diagnosis diagnosis) {
        diagnosisMapper.insert(diagnosis);
        return diagnosis;
    }

    @Override
    public Diagnosis getById(Long id) {
        Diagnosis diagnosis = diagnosisMapper.selectById(id);
        if (diagnosis == null) {
            throw new BusinessException("诊断不存在");
        }
        return diagnosis;
    }

    @Override
    public PageResult<Diagnosis> page(long page, long size, Long recordId) {
        LambdaQueryWrapper<Diagnosis> wrapper = new LambdaQueryWrapper<>();
        if (recordId != null) {
            wrapper.eq(Diagnosis::getRecordId, recordId);
        }
        Page<Diagnosis> result = diagnosisMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    public Diagnosis update(Long id, Diagnosis diagnosis) {
        getById(id);
        diagnosis.setId(id);
        diagnosisMapper.updateById(diagnosis);
        return diagnosis;
    }

    @Override
    public void delete(Long id) {
        if (diagnosisMapper.selectById(id) == null) {
            throw new BusinessException("诊断不存在");
        }
        diagnosisMapper.deleteById(id);
    }

    @Override
    public List<Diagnosis> exportAll(Long recordId) {
        LambdaQueryWrapper<Diagnosis> wrapper = new LambdaQueryWrapper<>();
        if (recordId != null) {
            wrapper.eq(Diagnosis::getRecordId, recordId);
        }
        return diagnosisMapper.selectList(wrapper);
    }
}
