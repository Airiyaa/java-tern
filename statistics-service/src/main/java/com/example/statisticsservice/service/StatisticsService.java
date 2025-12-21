package com.example.statisticsservice.service;

import com.example.statisticsservice.vo.CourseAverageGradeVO;
import com.example.statisticsservice.vo.CourseHotVO;
import com.example.statisticsservice.vo.PassRateVO;

import java.util.List;

public interface StatisticsService {
    List<CourseHotVO> getCourseHotList();
    List<CourseAverageGradeVO> getCourseAverageGrades();
    List<PassRateVO> getPassRate();
}