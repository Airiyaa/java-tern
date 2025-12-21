package com.example.statisticsservice.vo;

import lombok.Data;

@Data
public class PassRateVO {
    private Long courseId;
    private String courseName;
    private Double passRate;
}