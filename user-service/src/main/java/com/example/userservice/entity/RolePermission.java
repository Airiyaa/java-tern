package com.example.userservice.entity;

import com.baomidou.mybatisplus.annotation.TableName;

/**
 * 角色权限关联实体
 * 说明：映射数据库表 role_permissions，维护角色与权限的关联关系。
 */
@TableName("role_permissions")
public class RolePermission {
    private Long id;
    private Long roleId;
    private Long permissionId;
    private Integer status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public Long getPermissionId() {
        return permissionId;
    }

    public void setPermissionId(Long permissionId) {
        this.permissionId = permissionId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}

