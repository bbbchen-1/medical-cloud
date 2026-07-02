package com.bbb.medical.auth.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.bbb.medical.auth.dto.LoginRequest;
import com.bbb.medical.auth.dto.LoginResponse;
import com.bbb.medical.auth.dto.RegisterRequest;
import com.bbb.medical.auth.entity.User;
import com.bbb.medical.auth.mapper.UserMapper;
import com.bbb.medical.auth.service.AuthService;
import com.bbb.medical.common.exception.BusinessException;
import com.bbb.medical.common.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;

    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, request.getUsername()));
        if (user == null) {
            throw new BusinessException(401, "用户不存在");
        }
        String encoded = encodePassword(request.getPassword());
        if (!encoded.equals(user.getPassword())) {
            throw new BusinessException(401, "密码错误");
        }
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new BusinessException(403, "账号已禁用");
        }
        String token = JwtUtil.generateToken(user.getUsername(), Map.of("userId", user.getId()));
        return new LoginResponse(token, user.getUsername(), user.getId());
    }

    @Override
    public User register(RegisterRequest request) {
        Long count = userMapper.selectCount(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, request.getUsername()));
        if (count > 0) {
            throw new BusinessException("用户名已存在");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(encodePassword(request.getPassword()));
        user.setNickname(StringUtils.hasText(request.getNickname()) ? request.getNickname() : request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setRoleId(2L);
        user.setStatus(1);
        userMapper.insert(user);
        user.setPassword(null);
        return user;
    }

    static String encodePassword(String raw) {
        return DigestUtils.md5DigestAsHex(raw.getBytes(StandardCharsets.UTF_8));
    }
}
