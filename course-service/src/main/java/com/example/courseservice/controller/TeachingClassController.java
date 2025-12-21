package com.example.courseservice.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.courseservice.common.ApiResponse;
import com.example.courseservice.dto.TeachingClassDTO;
import com.example.courseservice.service.TeachingClassService;
import com.example.courseservice.vo.TeachingClassVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 教学班级控制器
 * 说明：提供教学班级的CRUD接口
 */
@RestController
@RequestMapping("/api/v1/teaching-classes")
@RequiredArgsConstructor
public class TeachingClassController {

    private final TeachingClassService teachingClassService;

    /**
     * 分页查询教学班级列表
     * GET /api/v1/teaching-classes?pageNum=1&pageSize=10&semester=2024-2025-1
     */
    @GetMapping
    public ApiResponse<Page<TeachingClassVO>> listTeachingClasses(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String semester) {
        try {
            Page<TeachingClassVO> page = teachingClassService.listTeachingClasses(pageNum, pageSize, semester);
            return ApiResponse.success(page);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 根据ID查询教学班级详情
     * GET /api/v1/teaching-classes/{id}
     */
    @GetMapping("/{id}")
    public ApiResponse<TeachingClassVO> getTeachingClassById(@PathVariable Long id) {
        try {
            TeachingClassVO teachingClass = teachingClassService.getTeachingClassById(id);
            return ApiResponse.success(teachingClass);
        } catch (RuntimeException e) {
            return ApiResponse.notFound(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 创建教学班级
     * POST /api/v1/teaching-classes
     */
    @PostMapping
    public ApiResponse<TeachingClassVO> createTeachingClass(@Valid @RequestBody TeachingClassDTO dto) {
        try {
            TeachingClassVO teachingClass = teachingClassService.createTeachingClass(dto);
            return ApiResponse.success("教学班级创建成功", teachingClass);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 更新教学班级
     * PUT /api/v1/teaching-classes/{id}
     */
    @PutMapping("/{id}")
    public ApiResponse<TeachingClassVO> updateTeachingClass(@PathVariable Long id, @Valid @RequestBody TeachingClassDTO dto) {
        try {
            TeachingClassVO teachingClass = teachingClassService.updateTeachingClass(id, dto);
            return ApiResponse.success("教学班级更新成功", teachingClass);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 删除教学班级
     * DELETE /api/v1/teaching-classes/{id}
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteTeachingClass(@PathVariable Long id) {
        try {
            teachingClassService.deleteTeachingClass(id);
            return ApiResponse.success("教学班级删除成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 内部接口：增加选课人数
     * PUT /api/v1/teaching-classes/{id}/increment
     */
    @PutMapping("/{id}/increment")
    public ApiResponse<Void> incrementEnrolled(@PathVariable Long id) {
        try {
            teachingClassService.incrementEnrolled(id);
            return ApiResponse.success("人数增加成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 内部接口：减少选课人数
     * PUT /api/v1/teaching-classes/{id}/decrement
     */
    @PutMapping("/{id}/decrement")
    public ApiResponse<Void> decrementEnrolled(@PathVariable Long id) {
        try {
            teachingClassService.decrementEnrolled(id);
            return ApiResponse.success("人数减少成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}
