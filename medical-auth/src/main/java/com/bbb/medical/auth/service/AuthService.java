package com.bbb.medical.auth.service;

import com.bbb.medical.auth.dto.LoginRequest;
import com.bbb.medical.auth.dto.LoginResponse;
import com.bbb.medical.auth.dto.RegisterRequest;
import com.bbb.medical.auth.entity.User;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    User register(RegisterRequest request);
}
