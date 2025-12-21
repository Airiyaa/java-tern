package com.example.statisticsservice.client;

import com.example.statisticsservice.vo.CourseAverageGradeVO;
import com.example.statisticsservice.vo.PassRateVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "grade-service")
public interface GradeClient {
    @GetMapping("/api/v1/grades/course-average")
    List<CourseAverageGradeVO> getCourseAverageGrades();

    @GetMapping("/api/v1/grades/pass-rate")
    List<PassRateVO> getPassRate();
}