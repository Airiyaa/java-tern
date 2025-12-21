package com.example.statisticsservice.service.impl;

import com.example.statisticsservice.client.CourseClient;
import com.example.statisticsservice.client.GradeClient;
import com.example.statisticsservice.service.StatisticsService;
import com.example.statisticsservice.vo.CourseAverageGradeVO;
import com.example.statisticsservice.vo.CourseHotVO;
import com.example.statisticsservice.vo.PassRateVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StatisticsServiceImpl implements StatisticsService {

    private final CourseClient courseClient;
    private final GradeClient gradeClient;

    @Override
    public List<CourseHotVO> getCourseHotList() {
        return courseClient.getCourseHotList();
    }

    @Override
    public List<CourseAverageGradeVO> getCourseAverageGrades() {
        return gradeClient.getCourseAverageGrades();
    }

    @Override
    public List<PassRateVO> getPassRate() {
        return gradeClient.getPassRate();
    }
}