package com.zhenmaitang.clinic_sys.service;

import com.zhenmaitang.clinic_sys.entity.User;
import com.zhenmaitang.clinic_sys.dto.UserRegistrationRequest;

import java.util.List;

public interface UserService {
    
    User findByUsername(String username);
    
    User findById(Long id);
    
    List<User> findAll();
    
    User createUser(UserRegistrationRequest request);
    
    User updateUser(User user);
    
    void deleteUser(Long id);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
} 