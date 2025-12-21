package com.example.userservice.service;

import com.example.userservice.dto.UserCreateDTO;
import com.example.userservice.dto.UserUpdateDTO;
import com.example.userservice.vo.UserVO;

import java.util.List;

/**
 * 用户服务接口
 * 说明：定义用户相关的业务方法。
 */
public interface UserService {
    /**
     * 查询用户列表
     * @return 用户VO列表
     */
    List<UserVO> listUsers();

    /**
     * 根据ID查询用户
     * @param id 用户ID
     * @return 用户VO
     */
    UserVO getUserById(Long id);

    /**
     * 创建用户
     * @param dto 创建请求
     */
    void createUser(UserCreateDTO dto);

    /**
     * 更新用户
     * @param id 用户ID
     * @param dto 更新请求
     */
    void updateUser(Long id, UserUpdateDTO dto);

    /**
     * 删除用户
     * @param id 用户ID
     */
    void deleteUser(Long id);

    /**
     * 为用户分配角色
     * @param userId 用户ID
     * @param roleIds 角色ID列表
     */
    void assignRoles(Long userId, List<Long> roleIds);
}

