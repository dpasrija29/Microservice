package com.abhishkT.blogrestapi.service;

import com.abhishkT.blogrestapi.payload.LoginDto;
import com.abhishkT.blogrestapi.payload.RegisterDto;

public interface AuthService {
    String login(LoginDto loginDto);

    String register(RegisterDto registerDto);
}
