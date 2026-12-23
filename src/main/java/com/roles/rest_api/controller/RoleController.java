package com.roles.rest_api.controller;

import java.util.List;
import java.util.Set;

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
import com.roles.rest_api.entity.PermissionEntity;
import com.roles.rest_api.entity.RoleEntity;
import com.roles.rest_api.service.RoleService;

@RestController
@RequestMapping("/roles")
public class RoleController {

    private final RoleService roleService;

    // Constructor Injection
    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    // Insert
    @PostMapping
    public RoleEntity insert(@RequestBody RoleEntity role) {
        return roleService.insert(role);
    }

    // Update
    @PutMapping("/{id}")
    public RoleEntity update(
            @PathVariable int id,
            @RequestBody RoleEntity role) {

        return roleService.update(id, role);
    }

    // Get by ID
    @GetMapping("/{id}")
    public RoleEntity getDataById(@PathVariable int id) {
        return roleService.getDataById(id);
    }

    // Get all data
    @GetMapping("/all")
    public List<RoleEntity> getAllData() {
        return roleService.getAllData();
    }

    // Pagination
    @GetMapping("/pagination")
    public Page<RoleEntity> getDataPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return roleService.getDataPagination(page, size);
    }

    // Get all Permissions by Role ID
    @GetMapping("/{roleId}/permissions")
    public Set<PermissionEntity> getAllPermissionsByRoleId(
            @PathVariable int roleId) {

        return roleService.getAllPermissionsByRoleId(roleId);
    }

    // Get all Menus by Role ID
    @GetMapping("/{roleId}/menus")
    public Set<MenuEntity> getAllMenusByRoleId(
            @PathVariable int roleId) {

        return roleService.getAllMenusByRoleId(roleId);
    }
}