package com.example.userservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.userservice.dto.AuthRequest;
import com.example.userservice.dto.AuthResponse;
import com.example.userservice.entity.User;
import com.example.userservice.mapper.UserMapper;
import com.example.userservice.security.JwtTokenProvider;
import com.example.userservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 认证服务实现类
 */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private static final Logger logger = LoggerFactory.getLogger(AuthServiceImpl.class);
    
    @Override
    public AuthResponse login(AuthRequest authRequest) {
        // 根据用户名查询用户
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, authRequest.getUsername())
                   .eq(User::getStatus, 1); // 只查询启用状态的用户
        
        User user = userMapper.selectOne(queryWrapper);
        if (logger.isDebugEnabled()) {
            logger.debug("Login attempt for username='{}'. userFound={}", authRequest.getUsername(), user != null);
        }
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        // 验证密码
        boolean matches = passwordEncoder.matches(authRequest.getPassword(), user.getPassword());
        if (logger.isDebugEnabled()) {
            logger.debug("Password match for username='{}': {} (dbHash={})", authRequest.getUsername(), matches, user.getPassword());
        }
        if (!matches) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        // 生成JWT令牌
        String token = jwtTokenProvider.generateToken(user.getUsername(), user.getId());
        long expireInSeconds = jwtTokenProvider.getExpirationInSeconds();
        
        return new AuthResponse(token, expireInSeconds);
    }
    
    @Override
    public void register(AuthRequest authRequest) {
        // 检查用户名是否已存在
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, authRequest.getUsername());
        User existUser = userMapper.selectOne(queryWrapper);
        if (existUser != null) {
            throw new RuntimeException("用户名已存在");
        }
        
        // 创建新用户
        User user = new User();
        user.setUsername(authRequest.getUsername());
        user.setPassword(passwordEncoder.encode(authRequest.getPassword()));
        user.setEmail(""); // 注册时邮箱为空，后续可补充
        user.setRealName(""); // 注册时真实姓名为空，后续可补充
        user.setStatus(1); // 默认启用
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        
        // 保存用户
        int result = userMapper.insert(user);
        if (result <= 0) {
            throw new RuntimeException("注册失败");
        }
    }
}