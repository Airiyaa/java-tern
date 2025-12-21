package com.example.courseservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 教学班级创建/更新 DTO
 */
@Data
public class TeachingClassDTO {
    
    @NotNull(message = "课程ID不能为空")
    private Long courseId;
    
    @NotNull(message = "教师ID不能为空")
    private Long teacherId;
    
    @NotBlank(message = "班级名称不能为空")
    private String className;
    
    @NotBlank(message = "学期不能为空")
    private String semester;
    
    private String classTime;
    
    private String classroom;
    
    @NotNull(message = "容量不能为空")
    private Integer capacity;
    
    private Integer status;
}
