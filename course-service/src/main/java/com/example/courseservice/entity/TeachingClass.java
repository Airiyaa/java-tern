package com.example.courseservice.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 教学班级实体类
 * 说明：映射数据库表 teaching_class，对应某学期开设的课程班级
 */
@Data
@TableName("teaching_class")
public class TeachingClass {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    /**
     * 课程ID
     */
    private Long courseId;
    
    /**
     * 教师ID（关联user-service的用户表）
     */
    private Long teacherId;
    
    /**
     * 班级名称
     */
    private String className;
    
    /**
     * 学期（如：2024-2025-1）
     */
    private String semester;
    
    /**
     * 上课时间
     */
    private String classTime;
    
    /**
     * 上课地点
     */
    private String classroom;
    
    /**
     * 容量上限
     */
    private Integer capacity;
    
    /**
     * 当前已选人数
     */
    private Integer enrolled;
    
    /**
     * 状态（0-停用 1-开放选课 2-进行中 3-已结束）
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
