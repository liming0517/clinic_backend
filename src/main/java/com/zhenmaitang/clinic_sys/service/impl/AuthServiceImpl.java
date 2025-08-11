package com.zhenmaitang.clinic_sys.service.impl;

import com.zhenmaitang.clinic_sys.dto.LoginRequest;
import com.zhenmaitang.clinic_sys.dto.LoginResponse;
import com.zhenmaitang.clinic_sys.dto.UserRegistrationRequest;
import com.zhenmaitang.clinic_sys.entity.User;
import com.zhenmaitang.clinic_sys.service.AuthService;
import com.zhenmaitang.clinic_sys.service.UserService;
import com.zhenmaitang.clinic_sys.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Override
    public LoginResponse login(LoginRequest request) {
        // 验证用户名和密码
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtUtil.generateToken(userDetails);

        // 获取用户信息
        User user = userService.findByUsername(userDetails.getUsername());

        return new LoginResponse(token, user.getUsername(), user.getRole(), user.getFullName());
    }

    @Override
    public void register(UserRegistrationRequest request) {
        userService.createUser(request);
    }
} 