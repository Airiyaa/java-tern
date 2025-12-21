package com.example.userservice.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.security.core.Authentication;

import java.util.List;

/**
 * JWT 工具类
 * 说明：负责 JWT 的生成、解析与校验。当前为骨架，不包含具体实现。
 */
@Component
public class JwtTokenProvider {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration-seconds}")
    private long expirationSeconds;

    /**
     * 生成 JWT Token
     * @param username 用户名
     * @param userId 用户ID
     * @return token 字符串
     */
    public String generateToken(String username, Long userId) {
        throw new UnsupportedOperationException("JWT 生成逻辑暂未实现");
    }

    /**
     * 根据 Token 获取认证信息
     * @param token JWT 字符串
     * @return Authentication 认证对象
     */
    public Authentication getAuthentication(String token) {
        throw new UnsupportedOperationException("JWT 解析认证逻辑暂未实现");
    }

    /**
     * 校验 Token 是否有效
     * @param token JWT 字符串
     * @return 是否有效
     */
    public boolean validateToken(String token) {
        throw new UnsupportedOperationException("JWT 校验逻辑暂未实现");
    }

    /**
     * 获取过期秒数
     * @return 过期时间（秒）
     */
    public long getExpirationSeconds() {
        return expirationSeconds;
    }

    /**
     * 获取过期秒数（别名方法）
     * @return 过期时间（秒）
     */
    public long getExpirationInSeconds() {
        return expirationSeconds;
    }
}

