package com.roles.rest_api.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.roles.rest_api.entity.MenuEntity;
import com.roles.rest_api.service.MenuService;

@RestController
@RequestMapping("/menus")
public class MenuController {

    private final MenuService menuService;

    // Constructor Injection
    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    // Insert
    @PostMapping
    public MenuEntity insert(@RequestBody MenuEntity menu) {
        return menuService.insert(menu);
    }

    // Update
    @PutMapping("/{id}")
    public MenuEntity update(
            @PathVariable int id,
            @RequestBody MenuEntity menu) {

        return menuService.update(id, menu);
    }

    // Get by ID
    @GetMapping("/{id}")
    public MenuEntity getDataById(@PathVariable int id) {
        return menuService.getDataById(id);
    }

    // Get all data
    @GetMapping("/all")
    public List<MenuEntity> getAllData() {
        return menuService.getAllData();
    }

    // Pagination
    @GetMapping("/pagination")
    public Page<MenuEntity> getDataPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return menuService.getDataPagination(page, size);
    }
}