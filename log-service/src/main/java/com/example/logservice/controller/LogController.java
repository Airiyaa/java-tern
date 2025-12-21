package com.example.logservice.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.logservice.common.ApiResponse;
import com.example.logservice.dto.OperationLogCreateDTO;
import com.example.logservice.entity.OperationLog;
import com.example.logservice.service.OperationLogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/logs")
@RequiredArgsConstructor
public class LogController {
    private final OperationLogService operationLogService;
    @PostMapping
    public ApiResponse<OperationLog> create(@Valid @RequestBody OperationLogCreateDTO dto) {
        OperationLog log = operationLogService.save(dto);
        return ApiResponse.success("保存成功", log);
    }
    @GetMapping
    public ApiResponse<Page<OperationLog>> list(@RequestParam(defaultValue = "1") int pageNum,
                                                @RequestParam(defaultValue = "10") int pageSize) {
        Page<OperationLog> page = operationLogService.page(pageNum, pageSize);
        return ApiResponse.success(page);
    }
}
