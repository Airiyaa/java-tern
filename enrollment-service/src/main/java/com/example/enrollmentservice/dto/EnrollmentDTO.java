package com.example.enrollmentservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 选课请求 DTO
 */
@Data
public class EnrollmentDTO {
    
    @NotNull(message = "教学班级ID不能为空")
    private Long teachingClassId;
}
