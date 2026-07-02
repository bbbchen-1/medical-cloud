package com.bbb.medical.pharmacy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.pharmacy.entity.Medicine;
import com.bbb.medical.pharmacy.mapper.MedicineMapper;
import com.bbb.medical.pharmacy.service.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicineServiceImpl implements MedicineService {

    private final MedicineMapper medicineMapper;

    @Override
    @CacheEvict(value = "pharmacy", allEntries = true)
    public Medicine create(Medicine medicine) {
        medicineMapper.insert(medicine);
        return medicine;
    }

    @Override
    @Cacheable(value = "pharmacy", key = "'medicine:' + #id")
    public Medicine getById(Long id) {
        Medicine medicine = medicineMapper.selectById(id);
        if (medicine == null) {
            throw new BusinessException("药品不存在");
        }
        return medicine;
    }

    @Override
    @Cacheable(value = "pharmacy", key = "'medicine:page:' + #page + ':' + #size + ':' + (#keyword == null ? '' : #keyword)")
    public PageResult<Medicine> page(long page, long size, String keyword) {
        LambdaQueryWrapper<Medicine> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Medicine::getName, keyword).or().like(Medicine::getCode, keyword);
        }
        Page<Medicine> result = medicineMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    @CacheEvict(value = "pharmacy", allEntries = true)
    public Medicine update(Long id, Medicine medicine) {
        getById(id);
        medicine.setId(id);
        medicineMapper.updateById(medicine);
        return medicine;
    }

    @Override
    @CacheEvict(value = "pharmacy", allEntries = true)
    public void delete(Long id) {
        if (medicineMapper.selectById(id) == null) {
            throw new BusinessException("药品不存在");
        }
        medicineMapper.deleteById(id);
    }

    @Override
    public List<Medicine> exportAll(String keyword) {
        LambdaQueryWrapper<Medicine> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Medicine::getName, keyword);
        }
        return medicineMapper.selectList(wrapper);
    }
}
