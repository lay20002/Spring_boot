package com.roles.rest_api.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.roles.rest_api.entity.MenuEntity;
import com.roles.rest_api.entity.PermissionEntity;
import com.roles.rest_api.entity.RoleEntity;
import com.roles.rest_api.repository.RoleRepository;
import com.roles.rest_api.service.RoleService;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    // Constructor Injection
    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    // Insert
    @Override
    public RoleEntity insert(RoleEntity role) {
        return roleRepository.save(role);
    }

    // Update
    @Override
    public RoleEntity update(int id, RoleEntity role) {

        RoleEntity existingRole = getDataById(id);

        existingRole.setName(role.getName());
        existingRole.setDescription(role.getDescription());

        return roleRepository.save(existingRole);
    }

    // Get by ID
    @Override
    public RoleEntity getDataById(int id) {

        return roleRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Role not found: " + id
            ));
    }

    // Get all data
    @Override
    public List<RoleEntity> getAllData() {
        return roleRepository.findAll();
    }

    // Pagination
    @Override
    public Page<RoleEntity> getDataPagination(int page, int size) {

        return roleRepository.findAll(
            PageRequest.of(page, size)
        );
    }

    // Get Permissions by Role ID
    @Override
    public Set<PermissionEntity> getAllPermissionsByRoleId(
            int roleId) {

        RoleEntity role = getDataById(roleId);

        return new HashSet<>(role.getPermissions());
    }

    // Get Menus by Role ID
    @Override
    public Set<MenuEntity> getAllMenusByRoleId(int roleId) {

        RoleEntity role = getDataById(roleId);

        return new HashSet<>(role.getMenus());
    }
}