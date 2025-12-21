package com.example.enrollmentservice.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 选课记录实体类
 * 说明：映射数据库表 enrollment，记录学生选课情况
 */
@Data
@TableName("enrollment")
public class Enrollment {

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
     * 选课状态（0-已选课 1-已退课）
     */
    private Integer status;
    
    /**
     * 选课时间
     */
    private LocalDateTime enrollTime;
    
    /**
     * 退课时间
     */
    private LocalDateTime dropTime;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
