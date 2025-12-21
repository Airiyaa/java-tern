package com.example.notificationservice.controller;

import com.example.notificationservice.common.ApiResponse;
import com.example.notificationservice.dto.NotificationCreateDTO;
import com.example.notificationservice.service.NotificationService;
import com.example.notificationservice.vo.NotificationVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;

    @PostMapping
    public ApiResponse<NotificationVO> create(@Valid @RequestBody NotificationCreateDTO dto,
                                              HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) return ApiResponse.unauthorized("未登录");
        NotificationVO vo = notificationService.create(userId, dto);
        return ApiResponse.success("创建成功", vo);
    }

    @GetMapping("/my")
    public ApiResponse<List<NotificationVO>> listMy(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) return ApiResponse.unauthorized("未登录");
        List<NotificationVO> list = notificationService.listMy(userId);
        return ApiResponse.success(list);
    }

    @PutMapping("/{id}/read")
    public ApiResponse<Void> markRead(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) return ApiResponse.unauthorized("未登录");
        boolean ok = notificationService.markRead(userId, id);
        if (!ok) return ApiResponse.badRequest("通知不存在或无权限");
        return ApiResponse.success("标记为已读", null);
    }
}
