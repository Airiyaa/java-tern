package com.example.statisticsservice.vo;

import lombok.Data;

@Data
public class CourseHotVO {
    private Long courseId;
    private String courseName;
    private Long enrollmentCount;
}