package com.roles.rest_api.service;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;

import com.roles.rest_api.entity.RoleEntity;
import com.roles.rest_api.entity.UserEntity;

public interface UserService {

    // Insert
    UserEntity insert(UserEntity user);

    // Update
    UserEntity update(int id, UserEntity user);

    // Get by ID
    UserEntity getDataById(int id);

    // Get all data
    List<UserEntity> getAllData();

    // Pagination
    Page<UserEntity> getAllDataWithPagination(int page, int size);

    // Get roles by User ID
    Set<RoleEntity> getRolesByUserId(int userId);

    // Assign Role to User
    UserEntity assignRoleToUser(int userId, int roleId);
}