package com.example.userservice.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * 登录/注册请求 DTO
 * 说明：封装认证接口的请求参数。
 */
public class AuthRequest {

    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

