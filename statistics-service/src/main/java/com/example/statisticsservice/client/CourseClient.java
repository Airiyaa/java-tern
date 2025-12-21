package com.example.statisticsservice.client;

import com.example.statisticsservice.vo.CourseHotVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "course-service")
public interface CourseClient {
    @GetMapping("/api/v1/courses/hot")
    List<CourseHotVO> getCourseHotList();
}