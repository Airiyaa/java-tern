package com.example.userservice.dto;

/**
 * 认证响应 DTO
 * 说明：封装认证结果，如 token 与过期秒数。
 */
public class AuthResponse {
    private String token;
    private long expireInSeconds;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public long getExpireInSeconds() {
        return expireInSeconds;
    }

    public void setExpireInSeconds(long expireInSeconds) {
        this.expireInSeconds = expireInSeconds;
    }

    public AuthResponse() {
    }

    public AuthResponse(String token, long expireInSeconds) {
        this.token = token;
        this.expireInSeconds = expireInSeconds;
    }
}

