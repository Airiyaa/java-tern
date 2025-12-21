package com.example.userservice.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis-Plus 配置
 * 说明：配置 Mapper 接口扫描路径。
 */
@Configuration
@MapperScan("com.example.userservice.mapper")
public class MybatisPlusConfig {
    // 预留配置类，无具体实现逻辑
}

