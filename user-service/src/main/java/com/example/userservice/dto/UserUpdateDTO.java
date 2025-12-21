package com.example.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

/**
 * 用户更新请求 DTO
 * 说明：用于管理员更新用户信息，字段可选。
 */
public class UserUpdateDTO {
    @Size(min = 6, message = "密码长度至少为6位")
    private String password;
    @Email(message = "邮箱格式不正确")
    private String email;
    private String realName;
    private Integer status;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}

