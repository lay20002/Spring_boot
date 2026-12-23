package com.roles.rest_api.service;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;

import com.roles.rest_api.entity.MenuEntity;
import com.roles.rest_api.entity.PermissionEntity;
import com.roles.rest_api.entity.RoleEntity;

public interface RoleService {

    // Insert
    RoleEntity insert(RoleEntity role);

    // Update
    RoleEntity update(int id, RoleEntity role);

    // Get by ID
    RoleEntity getDataById(int id);

    // Get all data
    List<RoleEntity> getAllData();

    // Pagination
    Page<RoleEntity> getDataPagination(int page, int size);

    // Get permissions by Role ID
    Set<PermissionEntity> getAllPermissionsByRoleId(int roleId);

    // Get menus by Role ID
    Set<MenuEntity> getAllMenusByRoleId(int roleId);
}