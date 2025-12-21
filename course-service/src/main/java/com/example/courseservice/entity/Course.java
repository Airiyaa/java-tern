package com.example.courseservice.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 课程实体类
 * 说明：映射数据库表 course，对应课程基础信息
 */
@Data
@TableName("course")
public class Course {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 课程编号
     */
    private String courseCode;
    
    /**
     * 课程名称
     */
    private String courseName;
    
    /**
     * 学分
     */
    private BigDecimal credits;
    
    /**
     * 课时
     */
    private Integer hours;
    
    /**
     * 课程类型（必修/选修）
     */
    private String courseType;
    
    /**
     * 课程描述
     */
    private String description;
    
    /**
     * 状态（0-停用 1-启用）
     */
    private Integer status;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
