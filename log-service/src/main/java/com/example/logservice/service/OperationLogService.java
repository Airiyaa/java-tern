package com.example.logservice.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.logservice.dto.OperationLogCreateDTO;
import com.example.logservice.entity.OperationLog;

public interface OperationLogService {
    OperationLog save(OperationLogCreateDTO dto);
    Page<OperationLog> page(int pageNum, int pageSize);
}
