package com.example.gradeservice.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 成绩视图对象
 */
@Data
public class GradeVO {
    
    private Long id;
    private Long studentId;
    private Long teachingClassId;
    private String courseName;  // 课程名称（需要调用course-service获取）
    private BigDecimal regularScore;
    private BigDecimal midtermScore;
    private BigDecimal finalScore;
    private BigDecimal totalScore;
    private String gradeLevel;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
