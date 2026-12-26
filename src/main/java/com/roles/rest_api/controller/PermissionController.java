package com.roles.rest_api.controller;

import java.util.List;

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
import com.roles.rest_api.service.PermissionService;

@RestController
@RequestMapping("/permissions")
public class PermissionController {

    private final PermissionService permissionService;

    public PermissionController(
            PermissionService permissionService) {

        this.permissionService = permissionService;
    }

    // Insert
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PermissionEntity insert(
            @RequestBody PermissionEntity permission) {

        return permissionService.insert(permission);
    }

    // Update
    @PutMapping("/{id}")
    public PermissionEntity update(
            @PathVariable int id,
            @RequestBody PermissionEntity permission) {

        return permissionService.update(id, permission);
    }

    // Get Data By ID
    @GetMapping("/{id}")
    public PermissionEntity getDataById(@PathVariable int id) {

        return permissionService.getDataById(id);
    }

    // Get All Data
    @GetMapping("/all")
    public List<PermissionEntity> getAllData() {

        return permissionService.getAllData();
    }

    // Pagination
    @GetMapping("/pagination")
    public Page<PermissionEntity> getDataPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return permissionService.getDataPagination(page, size);
    }

    // Delete
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {

        permissionService.delete(id);
    }
}