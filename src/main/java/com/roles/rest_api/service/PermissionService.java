package com.roles.rest_api.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.roles.rest_api.entity.PermissionEntity;

public interface PermissionService {

    // Insert
    PermissionEntity insert(PermissionEntity permission);

    // Update
    PermissionEntity update(int id, PermissionEntity permission);

    // Get by ID
    PermissionEntity getDataById(int id);

    // Get all data
    List<PermissionEntity> getAllData();

    // Pagination
    Page<PermissionEntity> getDataPagination(int page, int size);
}