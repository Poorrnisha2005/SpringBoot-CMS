package com.example.cms.services;

import com.example.cms.dto.LoginDto;
import com.example.cms.dto.RegisterDto;
import com.example.cms.models.User;

public interface AuthService {
    Object[] login(LoginDto loginDto);
    String register(RegisterDto registerDto);
}
