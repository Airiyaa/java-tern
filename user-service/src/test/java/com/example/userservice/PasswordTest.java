package com.example.userservice;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // SQL脚本中的哈希值
        String hash = "$2a$10$N.ZOn9G6/YLFixAOPMg/h.z7pCu6v2XyFDtC4q0ZH1WCW5LQ.k8KS";
        
        // 测试常见密码
        String[] passwords = {"123456", "admin123", "password", "admin", "888888"};
        
        System.out.println("测试哪个密码匹配数据库中的哈希值：");
        System.out.println("Hash: " + hash);
        System.out.println();
        
        for (String pwd : passwords) {
            boolean matches = encoder.matches(pwd, hash);
            System.out.println("密码 [" + pwd + "] 匹配: " + matches);
        }
        
        // 生成新的哈希用于参考
        System.out.println("\n生成新的密码哈希：");
        System.out.println("123456 -> " + encoder.encode("123456"));
    }
}
