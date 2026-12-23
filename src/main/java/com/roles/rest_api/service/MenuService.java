package com.roles.rest_api.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.roles.rest_api.entity.MenuEntity;

public interface MenuService {

    // Insert
    MenuEntity insert(MenuEntity menu);

    // Update
    MenuEntity update(int id, MenuEntity menu);

    // Get by ID
    MenuEntity getDataById(int id);

    // Get all data
    List<MenuEntity> getAllData();

    // Pagination
    Page<MenuEntity> getDataPagination(int page, int size);
}