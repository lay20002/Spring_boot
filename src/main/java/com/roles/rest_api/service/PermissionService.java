package com.roles.rest_api.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.roles.rest_api.entity.PermissionEntity;

public interface PermissionService {

    PermissionEntity insert(PermissionEntity permission);

    PermissionEntity update(int id, PermissionEntity permission);

    PermissionEntity getDataById(int id);

    List<PermissionEntity> getAllData();

    Page<PermissionEntity> getDataPagination(int page, int size);

    void delete(int id);
}