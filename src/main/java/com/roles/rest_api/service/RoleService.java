package com.roles.rest_api.service;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;

import com.roles.rest_api.entity.PermissionEntity;
import com.roles.rest_api.entity.RoleEntity;

public interface RoleService {

    RoleEntity insert(RoleEntity role);

    RoleEntity update(int id, RoleEntity role);

    RoleEntity getDataById(int id);

    List<RoleEntity> getAllData();

    Page<RoleEntity> getDataPagination(int page, int size);

    Set<PermissionEntity> getAllDataPermissionByRoleId(int roleId);

    void delete(int id);
}