package com.example.userservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.userservice.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper 接口
 * 说明：提供对 users 表的基本 CRUD 操作。
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    // 预留自定义 SQL 方法
}

