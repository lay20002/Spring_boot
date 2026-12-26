package com.roles.rest_api.controller;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.roles.rest_api.entity.PermissionEntity;
import com.roles.rest_api.entity.RoleEntity;
import com.roles.rest_api.service.RoleService;

@RestController
@RequestMapping("/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    // Insert
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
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

    // Get Data By ID
    @GetMapping("/{id}")
    public RoleEntity getDataById(@PathVariable int id) {

        return roleService.getDataById(id);
    }

    // Get All Data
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

    // Get Permissions By Role ID
    @GetMapping("/{roleId}/permissions")
    public Set<PermissionEntity> getAllDataPermissionByRoleId(
            @PathVariable int roleId) {

        return roleService.getAllDataPermissionByRoleId(roleId);
    }

    // Delete
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {

        roleService.delete(id);
    }
}