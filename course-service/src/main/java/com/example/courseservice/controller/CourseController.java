package com.example.courseservice.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.courseservice.common.ApiResponse;
import com.example.courseservice.dto.CourseDTO;
import com.example.courseservice.service.CourseService;
import com.example.courseservice.vo.CourseVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 课程控制器
 * 说明：提供课程的CRUD接口
 */
@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    /**
     * 分页查询课程列表
     * GET /api/v1/courses?pageNum=1&pageSize=10&keyword=数学
     */
    @GetMapping
    public ApiResponse<Page<CourseVO>> listCourses(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword) {
        try {
            Page<CourseVO> page = courseService.listCourses(pageNum, pageSize, keyword);
            return ApiResponse.success(page);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 根据ID查询课程详情
     * GET /api/v1/courses/{id}
     */
    @GetMapping("/{id}")
    public ApiResponse<CourseVO> getCourseById(@PathVariable Long id) {
        try {
            CourseVO course = courseService.getCourseById(id);
            return ApiResponse.success(course);
        } catch (RuntimeException e) {
            return ApiResponse.notFound(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 创建课程
     * POST /api/v1/courses
     */
    @PostMapping
    public ApiResponse<CourseVO> createCourse(@Valid @RequestBody CourseDTO dto) {
        try {
            CourseVO course = courseService.createCourse(dto);
            return ApiResponse.success("课程创建成功", course);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 更新课程
     * PUT /api/v1/courses/{id}
     */
    @PutMapping("/{id}")
    public ApiResponse<CourseVO> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseDTO dto) {
        try {
            CourseVO course = courseService.updateCourse(id, dto);
            return ApiResponse.success("课程更新成功", course);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 删除课程
     * DELETE /api/v1/courses/{id}
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCourse(@PathVariable Long id) {
        try {
            courseService.deleteCourse(id);
            return ApiResponse.success("课程删除成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}
