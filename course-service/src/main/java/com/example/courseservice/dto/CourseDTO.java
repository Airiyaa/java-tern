package com.example.courseservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 课程创建/更新 DTO
 */
@Data
public class CourseDTO {
    
    @NotBlank(message = "课程编号不能为空")
    private String courseCode;
    
    @NotBlank(message = "课程名称不能为空")
    private String courseName;
    
    @NotNull(message = "学分不能为空")
    private BigDecimal credits;
    
    @NotNull(message = "课时不能为空")
    private Integer hours;
    
    @NotBlank(message = "课程类型不能为空")
    private String courseType;
    
    private String description;
    
    private Integer status;
}
