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

import com.roles.rest_api.entity.RoleEntity;
import com.roles.rest_api.entity.UserEntity;
import com.roles.rest_api.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    // Constructor Injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Insert
    @PostMapping
    public UserEntity insert(@RequestBody UserEntity user) {
        return userService.insert(user);
    }

    // Update
    @PutMapping("/{id}")
    public UserEntity update(
            @PathVariable int id,
            @RequestBody UserEntity user) {

        return userService.update(id, user);
    }

    // Get by ID
    @GetMapping("/{id}")
    public UserEntity getDataById(@PathVariable int id) {
        return userService.getDataById(id);
    }

    // Get all data
    @GetMapping("/all")
    public List<UserEntity> getAllData() {
        return userService.getAllData();
    }

    // Pagination
    @GetMapping("/pagination")
    public Page<UserEntity> getAllDataWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return userService.getAllDataWithPagination(page, size);
    }

    // Get Roles by User ID
    @GetMapping("/{userId}/roles")
    public Set<RoleEntity> getRolesByUserId(
            @PathVariable int userId) {

        return userService.getRolesByUserId(userId);
    }

    // Assign Role to User
    @PostMapping("/{userId}/roles/{roleId}")
    public UserEntity assignRoleToUser(
            @PathVariable int userId,
            @PathVariable int roleId) {

        return userService.assignRoleToUser(userId, roleId);
    }
}