package com.example.statisticsservice.vo;

import lombok.Data;

@Data
public class CourseAverageGradeVO {
    private Long courseId;
    private String courseName;
    private Double averageGrade;
}