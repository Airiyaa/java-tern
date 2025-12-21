package com.example.userservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.userservice.entity.Permission;
import org.apache.ibatis.annotations.Mapper;

/**
 * 权限 Mapper 接口
 * 说明：提供对 permissions 表的基本 CRUD 操作。
 */
@Mapper
public interface PermissionMapper extends BaseMapper<Permission> {
}

