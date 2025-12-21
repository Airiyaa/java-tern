package com.example.userservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.userservice.entity.Role;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色 Mapper 接口
 * 说明：提供对 roles 表的基本 CRUD 操作。
 */
@Mapper
public interface RoleMapper extends BaseMapper<Role> {
}

