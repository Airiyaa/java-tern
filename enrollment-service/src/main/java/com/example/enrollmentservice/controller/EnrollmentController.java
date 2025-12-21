package com.example.enrollmentservice.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.enrollmentservice.common.ApiResponse;
import com.example.enrollmentservice.dto.EnrollmentDTO;
import com.example.enrollmentservice.service.EnrollmentService;
import com.example.enrollmentservice.vo.EnrollmentVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 选课控制器
 * 说明：提供选课、退课、查询选课记录接口
 */
@RestController
@RequestMapping("/api/v1/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    /**
     * 学生选课
     * POST /api/v1/enrollments
     */
    @PostMapping
    public ApiResponse<EnrollmentVO> enroll(@Valid @RequestBody EnrollmentDTO dto, HttpServletRequest request) {
        try {
            Long studentId = (Long) request.getAttribute("userId");
            if (studentId == null) {
                return ApiResponse.unauthorized("未登录");
            }
            
            EnrollmentVO enrollment = enrollmentService.enroll(studentId, dto);
            return ApiResponse.success("选课成功", enrollment);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 学生退课
     * DELETE /api/v1/enrollments/{id}
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> drop(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long studentId = (Long) request.getAttribute("userId");
            if (studentId == null) {
                return ApiResponse.unauthorized("未登录");
            }
            
            enrollmentService.drop(studentId, id);
            return ApiResponse.success("退课成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 查询我的选课列表
     * GET /api/v1/enrollments/my?pageNum=1&pageSize=10
     */
    @GetMapping("/my")
    public ApiResponse<Page<EnrollmentVO>> listMyEnrollments(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            HttpServletRequest request) {
        try {
            Long studentId = (Long) request.getAttribute("userId");
            if (studentId == null) {
                return ApiResponse.unauthorized("未登录");
            }
            
            Page<EnrollmentVO> page = enrollmentService.listMyEnrollments(studentId, pageNum, pageSize);
            return ApiResponse.success(page);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}
