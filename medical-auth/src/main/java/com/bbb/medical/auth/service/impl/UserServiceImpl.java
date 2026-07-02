package com.bbb.medical.auth.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.auth.entity.User;
import com.bbb.medical.auth.mapper.UserMapper;
import com.bbb.medical.auth.service.UserService;
import com.bbb.medical.common.PageResult;
import com.bbb.medical.common.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    @Override
    public User create(User user) {
        user.setPassword(AuthServiceImpl.encodePassword(user.getPassword()));
        userMapper.insert(user);
        user.setPassword(null);
        return user;
    }

    @Override
    public User getById(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        user.setPassword(null);
        return user;
    }

    @Override
    public PageResult<User> page(long page, long size, String keyword) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(User::getUsername, keyword).or().like(User::getNickname, keyword);
        }
        Page<User> result = userMapper.selectPage(new Page<>(page, size), wrapper);
        result.getRecords().forEach(u -> u.setPassword(null));
        return PageResult.of(result.getTotal(), page, size, result.getRecords());
    }

    @Override
    public User update(Long id, User user) {
        User existing = getById(id);
        user.setId(existing.getId());
        if (StringUtils.hasText(user.getPassword())) {
            user.setPassword(AuthServiceImpl.encodePassword(user.getPassword()));
        } else {
            user.setPassword(existing.getPassword());
        }
        userMapper.updateById(user);
        user.setPassword(null);
        return user;
    }

    @Override
    public void delete(Long id) {
        if (userMapper.selectById(id) == null) {
            throw new BusinessException("用户不存在");
        }
        userMapper.deleteById(id);
    }
}
