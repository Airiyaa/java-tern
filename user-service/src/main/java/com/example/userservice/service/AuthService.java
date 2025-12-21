package com.example.userservice.service;

import com.example.userservice.dto.AuthRequest;
import com.example.userservice.dto.AuthResponse;

/**
 * 认证服务接口
 * 说明：定义登录与注册相关服务方法。
 */
public interface AuthService {
    /**
     * 用户登录
     * @param request 登录请求参数
     * @return 认证响应（包含 token 等）
     */
    AuthResponse login(AuthRequest request);

    /**
     * 用户注册
     * @param request 注册请求参数
     */
    void register(AuthRequest request);
}

