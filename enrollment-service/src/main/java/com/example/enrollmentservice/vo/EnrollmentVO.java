package com.example.enrollmentservice.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 选课记录视图对象
 */
@Data
public class EnrollmentVO {
    
    private Long id;
    private Long studentId;
    private Long teachingClassId;
    private String courseName;  // 课程名称（需要调用course-service获取）
    private String semester;    // 学期
    private Integer status;
    private LocalDateTime enrollTime;
    private LocalDateTime dropTime;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
