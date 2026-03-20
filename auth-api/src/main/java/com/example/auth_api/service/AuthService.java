package com.example.auth_api.service;

import com.example.auth_api.models.request.AuthRequest;
import com.example.auth_api.models.response.LoginResponse;

public interface AuthService {
    void register(AuthRequest request);
    LoginResponse login(AuthRequest request);
}
