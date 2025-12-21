package com.example.logservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.logservice.entity.OperationLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OperationLogMapper extends BaseMapper<OperationLog> {
}
