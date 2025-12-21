package com.example.courseservice.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 课程视图对象
 */
@Data
public class CourseVO {
    
    private Long id;
    private String courseCode;
    private String courseName;
    private BigDecimal credits;
    private Integer hours;
    private String courseType;
    private String description;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
