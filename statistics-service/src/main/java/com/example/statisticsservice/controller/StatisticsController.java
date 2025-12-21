package com.example.statisticsservice.controller;

import com.example.statisticsservice.common.ApiResponse;
import com.example.statisticsservice.service.StatisticsService;
import com.example.statisticsservice.vo.CourseAverageGradeVO;
import com.example.statisticsservice.vo.CourseHotVO;
import com.example.statisticsservice.vo.PassRateVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/statistics")
@RequiredArgsConstructor
public class StatisticsController {

    private final StatisticsService statisticsService;

    @GetMapping("/course-hot")
    public ApiResponse<List<CourseHotVO>> getCourseHotList() {
        List<CourseHotVO> hotList = statisticsService.getCourseHotList();
        return ApiResponse.success("查询成功", hotList);
    }

    @GetMapping("/course-average-grade")
    public ApiResponse<List<CourseAverageGradeVO>> getCourseAverageGrades() {
        List<CourseAverageGradeVO> averageGrades = statisticsService.getCourseAverageGrades();
        return ApiResponse.success("查询成功", averageGrades);
    }

    @GetMapping("/pass-rate")
    public ApiResponse<List<PassRateVO>> getPassRate() {
        List<PassRateVO> passRate = statisticsService.getPassRate();
        return ApiResponse.success("查询成功", passRate);
    }
}