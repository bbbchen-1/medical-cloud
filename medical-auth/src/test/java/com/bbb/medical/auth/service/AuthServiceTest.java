package com.bbb.medical.auth.service;

import com.bbb.medical.auth.dto.LoginRequest;
import com.bbb.medical.auth.dto.LoginResponse;
import com.bbb.medical.auth.entity.User;
import com.bbb.medical.auth.mapper.UserMapper;
import com.bbb.medical.auth.service.impl.AuthServiceImpl;
import com.bbb.medical.common.exception.BusinessException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    private static final String PASSWORD_123456_MD5 = "e10adc3949ba59abbe56e057f20f883e";

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private AuthServiceImpl authService;

    private LoginRequest loginRequest(String username, String password) {
        LoginRequest request = new LoginRequest();
        request.setUsername(username);
        request.setPassword(password);
        return request;
    }

    @Test
    void loginSuccess() {
        User user = new User();
        user.setId(1L);
        user.setUsername("admin");
        user.setPassword(PASSWORD_123456_MD5);
        user.setStatus(1);
        when(userMapper.selectOne(any())).thenReturn(user);

        LoginResponse response = authService.login(loginRequest("admin", "123456"));
        assertNotNull(response.getToken());
        assertEquals("admin", response.getUsername());
    }

    @Test
    void loginUserNotFound() {
        when(userMapper.selectOne(any())).thenReturn(null);
        assertThrows(BusinessException.class, () -> authService.login(loginRequest("nobody", "123456")));
    }

    @Test
    void loginWrongPassword() {
        User user = new User();
        user.setUsername("admin");
        user.setPassword(PASSWORD_123456_MD5);
        when(userMapper.selectOne(any())).thenReturn(user);
        assertThrows(BusinessException.class, () -> authService.login(loginRequest("admin", "wrong")));
    }
}
