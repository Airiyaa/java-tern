package com.example.courseservice.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 教学班级视图对象
 */
@Data
public class TeachingClassVO {
    
    private Long id;
    private Long courseId;
    private String courseName;  // 关联课程名称
    private Long teacherId;
    private String className;
    private String semester;
    private String classTime;
    private String classroom;
    private Integer capacity;
    private Integer enrolled;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
