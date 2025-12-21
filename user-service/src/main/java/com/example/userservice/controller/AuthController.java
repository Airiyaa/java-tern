package com.example.userservice.controller;

import com.example.userservice.common.ApiResponse;
import com.example.userservice.dto.AuthRequest;
import com.example.userservice.dto.AuthResponse;
import com.example.userservice.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 认证控制器
 * 说明：提供登录与注册接口。
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * 登录接口
     * POST /api/v1/auth/login
     * @param request 登录请求
     * @return 认证响应（token、过期秒数）
     */
    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        try {
            AuthResponse response = authService.login(request);
            return ApiResponse.success("登录成功", response);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        }
    }

    /**
     * 注册接口
     * POST /api/v1/auth/register
     * @param request 注册请求
     */
    @PostMapping("/register")
    public ApiResponse<Void> register(@Valid @RequestBody AuthRequest request) {
        try {
            authService.register(request);
            return ApiResponse.success("注册成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        }
    }
}

