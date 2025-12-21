package com.example.enrollmentservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 选课服务启动类
 */
@SpringBootApplication
@MapperScan("com.example.enrollmentservice.mapper")
@EnableDiscoveryClient
@EnableFeignClients
public class EnrollmentServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(EnrollmentServiceApplication.class, args);
    }
}
