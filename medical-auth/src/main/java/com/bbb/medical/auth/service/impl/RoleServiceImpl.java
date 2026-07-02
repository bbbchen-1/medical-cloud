package com.bbb.medical.auth.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.auth.entity.Role;
import com.bbb.medical.auth.mapper.RoleMapper;
import com.bbb.medical.auth.service.RoleService;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleMapper roleMapper;

    @Override
    public Role create(Role role) {
        roleMapper.insert(role);
        return role;
    }

    @Override
    public Role getById(Long id) {
        Role role = roleMapper.selectById(id);
        if (role == null) {
            throw new BusinessException("角色不存在");
        }
        return role;
    }

    @Override
    public PageResult<Role> page(long page, long size, String keyword) {
        LambdaQueryWrapper<Role> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Role::getRoleName, keyword).or().like(Role::getRoleCode, keyword);
        }
        Page<Role> result = roleMapper.selectPage(new Page<>(page, size), wrapper);
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    public Role update(Long id, Role role) {
        getById(id);
        role.setId(id);
        roleMapper.updateById(role);
        return role;
    }

    @Override
    public void delete(Long id) {
        if (roleMapper.selectById(id) == null) {
            throw new BusinessException("角色不存在");
        }
        roleMapper.deleteById(id);
    }
}
