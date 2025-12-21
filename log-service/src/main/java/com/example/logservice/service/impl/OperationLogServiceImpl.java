package com.example.logservice.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.logservice.dto.OperationLogCreateDTO;
import com.example.logservice.entity.OperationLog;
import com.example.logservice.mapper.OperationLogMapper;
import com.example.logservice.service.OperationLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OperationLogServiceImpl implements OperationLogService {
    private final OperationLogMapper operationLogMapper;
    @Override
    public OperationLog save(OperationLogCreateDTO dto) {
        OperationLog log = new OperationLog();
        log.setUserId(dto.getUserId());
        log.setServiceName(dto.getServiceName());
        log.setOperation(dto.getOperation());
        log.setRequestPath(dto.getRequestPath());
        log.setMethod(dto.getMethod());
        log.setCreateTime(LocalDateTime.now());
        operationLogMapper.insert(log);
        return log;
    }
    @Override
    public Page<OperationLog> page(int pageNum, int pageSize) {
        Page<OperationLog> page = new Page<>(pageNum, pageSize);
        return operationLogMapper.selectPage(page, null);
    }
}
