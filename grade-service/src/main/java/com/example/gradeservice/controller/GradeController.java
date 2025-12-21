package com.example.gradeservice.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.gradeservice.common.ApiResponse;
import com.example.gradeservice.dto.GradeDTO;
import com.example.gradeservice.service.GradeService;
import com.example.gradeservice.vo.GradeVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 成绩控制器
 * 说明：提供成绩录入、查询、统计接口
 */
@RestController
@RequestMapping("/api/v1/grades")
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;

    /**
     * 录入或更新成绩（教师）
     * POST /api/v1/grades
     */
    @PostMapping
    public ApiResponse<GradeVO> saveGrade(@Valid @RequestBody GradeDTO dto) {
        try {
            GradeVO grade = gradeService.saveGrade(dto);
            return ApiResponse.success("成绩保存成功", grade);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 查询我的成绩（学生）
     * GET /api/v1/grades/my?pageNum=1&pageSize=10
     */
    @GetMapping("/my")
    public ApiResponse<Page<GradeVO>> listMyGrades(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            HttpServletRequest request) {
        try {
            Long studentId = (Long) request.getAttribute("userId");
            if (studentId == null) {
                return ApiResponse.unauthorized("未登录");
            }
            
            Page<GradeVO> page = gradeService.listStudentGrades(studentId, pageNum, pageSize);
            return ApiResponse.success(page);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 查询教学班级的所有成绩（教师）
     * GET /api/v1/grades/class/{teachingClassId}?pageNum=1&pageSize=10
     */
    @GetMapping("/class/{teachingClassId}")
    public ApiResponse<Page<GradeVO>> listClassGrades(
            @PathVariable Long teachingClassId,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        try {
            Page<GradeVO> page = gradeService.listClassGrades(teachingClassId, pageNum, pageSize);
            return ApiResponse.success(page);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 根据ID查询成绩详情
     * GET /api/v1/grades/{id}
     */
    @GetMapping("/{id}")
    public ApiResponse<GradeVO> getGradeById(@PathVariable Long id) {
        try {
            GradeVO grade = gradeService.getGradeById(id);
            return ApiResponse.success(grade);
        } catch (RuntimeException e) {
            return ApiResponse.notFound(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 删除成绩
     * DELETE /api/v1/grades/{id}
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteGrade(@PathVariable Long id) {
        try {
            gradeService.deleteGrade(id);
            return ApiResponse.success("成绩删除成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}
