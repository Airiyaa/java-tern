package com.example.gradeservice.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 成绩实体类
 * 说明：映射数据库表 grade，记录学生成绩
 */
@Data
@TableName("grade")
public class Grade {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 学生ID（关联user-service的用户表）
     */
    private Long studentId;
    
    /**
     * 教学班级ID（关联course-service的teaching_class表）
     */
    private Long teachingClassId;
    
    /**
     * 平时成绩
     */
    private BigDecimal regularScore;
    
    /**
     * 期中成绩
     */
    private BigDecimal midtermScore;
    
    /**
     * 期末成绩
     */
    private BigDecimal finalScore;
    
    /**
     * 总评成绩
     */
    private BigDecimal totalScore;
    
    /**
     * 等级（A/B/C/D/F）
     */
    private String gradeLevel;
    
    /**
     * 备注
     */
    private String remark;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
