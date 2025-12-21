package com.example.gradeservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 成绩服务启动类
 */
@SpringBootApplication
@MapperScan("com.example.gradeservice.mapper")
@EnableDiscoveryClient
@EnableFeignClients
public class GradeServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(GradeServiceApplication.class, args);
    }
}
