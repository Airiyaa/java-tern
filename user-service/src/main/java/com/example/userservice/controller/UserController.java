package com.example.userservice.controller;

import com.example.userservice.common.ApiResponse;
import com.example.userservice.dto.UserCreateDTO;
import com.example.userservice.dto.UserUpdateDTO;
import com.example.userservice.service.UserService;
import com.example.userservice.vo.UserVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理控制器
 * 说明：提供用户管理相关的管理员接口。
 */
@RestController
@RequestMapping("/api/v1/users")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 查询用户列表
     * GET /api/v1/users
     * @return 用户列表
     */
    @GetMapping
    public ApiResponse<List<UserVO>> listUsers() {
        try {
            List<UserVO> users = userService.listUsers();
            return ApiResponse.success("查询成功", users);
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 查询用户详情
     * GET /api/v1/users/{id}
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/{id}")
    public ApiResponse<UserVO> getUser(@PathVariable("id") Long id) {
        try {
            UserVO user = userService.getUserById(id);
            return ApiResponse.success("查询成功", user);
        } catch (RuntimeException e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    /**
     * 创建用户
     * POST /api/v1/users
     * @param dto 创建请求
     */
    @PostMapping
    public ApiResponse<Void> createUser(@Valid @RequestBody UserCreateDTO dto) {
        try {
            userService.createUser(dto);
            return ApiResponse.success("创建用户成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        }
    }

    /**
     * 更新用户
     * PUT /api/v1/users/{id}
     * @param id 用户ID
     * @param dto 更新请求
     */
    @PutMapping("/{id}")
    public ApiResponse<Void> updateUser(@PathVariable("id") Long id, @Valid @RequestBody UserUpdateDTO dto) {
        try {
            userService.updateUser(id, dto);
            return ApiResponse.success("更新用户成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        }
    }

    /**
     * 删除用户
     * DELETE /api/v1/users/{id}
     * @param id 用户ID
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteUser(@PathVariable("id") Long id) {
        try {
            userService.deleteUser(id);
            return ApiResponse.success("删除用户成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        }
    }

    /**
     * 为用户分配角色
     * POST /api/v1/users/{id}/roles
     * @param id 用户ID
     * @param roleIds 角色ID列表
     */
    @PostMapping("/{id}/roles")
    public ApiResponse<Void> assignRoles(@PathVariable("id") Long id, @RequestBody List<Long> roleIds) {
        try {
            userService.assignRoles(id, roleIds);
            return ApiResponse.success("分配角色成功", null);
        } catch (RuntimeException e) {
            return ApiResponse.badRequest(e.getMessage());
        }
    }
}

