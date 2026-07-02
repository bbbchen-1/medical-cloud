package com.bbb.medical.doctor.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.doctor.entity.Department;
import com.bbb.medical.doctor.mapper.DepartmentMapper;
import com.bbb.medical.doctor.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentMapper departmentMapper;

    @Override
    public Department create(Department department) {
        departmentMapper.insert(department);
        return department;
    }

    @Override
    public Department getById(Long id) {
        Department department = departmentMapper.selectById(id);
        if (department == null) {
            throw new BusinessException("科室不存在");
        }
        return department;
    }

    @Override
    public PageResult<Department> page(long page, long size, String keyword) {
        LambdaQueryWrapper<Department> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Department::getName, keyword);
        }
        Page<Department> result = departmentMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    public Department update(Long id, Department department) {
        getById(id);
        department.setId(id);
        departmentMapper.updateById(department);
        return department;
    }

    @Override
    public void delete(Long id) {
        if (departmentMapper.selectById(id) == null) {
            throw new BusinessException("科室不存在");
        }
        departmentMapper.deleteById(id);
    }

    @Override
    public List<Department> exportAll(String keyword) {
        LambdaQueryWrapper<Department> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Department::getName, keyword);
        }
        return departmentMapper.selectList(wrapper);
    }
}
