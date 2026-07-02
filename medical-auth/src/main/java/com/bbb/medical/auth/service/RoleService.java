package com.bbb.medical.auth.service;

import com.bbb.medical.auth.entity.Role;
import com.bbb.medical.common.PageResult;

public interface RoleService {

    Role create(Role role);

    Role getById(Long id);

    PageResult<Role> page(long page, long size, String keyword);

    Role update(Long id, Role role);

    void delete(Long id);
}
