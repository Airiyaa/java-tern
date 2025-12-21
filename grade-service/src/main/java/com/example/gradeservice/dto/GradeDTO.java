package com.example.gradeservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 成绩录入/更新 DTO
 */
@Data
public class GradeDTO {
    
    @NotNull(message = "学生ID不能为空")
    private Long studentId;
    
    @NotNull(message = "教学班级ID不能为空")
    private Long teachingClassId;
    
    private BigDecimal regularScore;
    
    private BigDecimal midtermScore;
    
    private BigDecimal finalScore;
    
    private String remark;
}
