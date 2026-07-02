package com.bbb.medical.doctor.service;

import com.bbb.medical.common.PageResult;
import com.bbb.medical.doctor.entity.Department;

import java.util.List;

public interface DepartmentService {

    Department create(Department department);

    Department getById(Long id);

    PageResult<Department> page(long page, long size, String keyword);

    Department update(Long id, Department department);

    void delete(Long id);

    List<Department> exportAll(String keyword);
}
