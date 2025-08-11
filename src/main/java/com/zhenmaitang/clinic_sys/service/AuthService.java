package com.zhenmaitang.clinic_sys.service;

import com.zhenmaitang.clinic_sys.dto.LoginRequest;
import com.zhenmaitang.clinic_sys.dto.LoginResponse;
import com.zhenmaitang.clinic_sys.dto.UserRegistrationRequest;

public interface AuthService {
    
    LoginResponse login(LoginRequest request);
    
    void register(UserRegistrationRequest request);
} 