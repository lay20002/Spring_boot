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

import com.roles.rest_api.entity.PermissionEntity;
import com.roles.rest_api.entity.RoleEntity;
import com.roles.rest_api.repository.PermissionRepository;
import com.roles.rest_api.repository.RoleRepository;
import com.roles.rest_api.service.RoleService;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    // Constructor Injection
    public RoleServiceImpl(
            RoleRepository roleRepository,
            PermissionRepository permissionRepository) {

        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    // Insert
    @Override
    public RoleEntity insert(RoleEntity role) {

        role.setPermissions(resolvePermissions(role.getPermissions()));

        return roleRepository.save(role);
    }

    // Update
    @Override
    public RoleEntity update(int id, RoleEntity role) {

        RoleEntity existingRole = getDataById(id);

        existingRole.setName(role.getName());
        existingRole.setDescription(role.getDescription());

        existingRole.setPermissions(
                resolvePermissions(role.getPermissions())
        );

        return roleRepository.save(existingRole);
    }

    // Get Data By ID
    @Override
    public RoleEntity getDataById(int id) {

        return roleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Role not found: " + id
                ));
    }

    // Get All Data
    @Override
    public List<RoleEntity> getAllData() {

        return roleRepository.findAll();
    }

    // Pagination
    @Override
    public Page<RoleEntity> getDataPagination(int page, int size) {

        if (page < 0 || size <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid page or size"
            );
        }

        return roleRepository.findAll(
                PageRequest.of(page, size)
        );
    }

    // Get Permissions By Role ID
    @Override
    public Set<PermissionEntity> getAllDataPermissionByRoleId(
            int roleId) {

        RoleEntity role = getDataById(roleId);

        return new HashSet<>(role.getPermissions());
    }

    // Validate Existing Permissions
    private Set<PermissionEntity> resolvePermissions(
            Set<PermissionEntity> permissions) {

        Set<PermissionEntity> result = new HashSet<>();

        if (permissions == null) {
            return result;
        }

        for (PermissionEntity permission : permissions) {

            if (permission == null || permission.getId() == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Permission ID is required"
                );
            }

            PermissionEntity existingPermission =
                    permissionRepository.findById(permission.getId())
                            .orElseThrow(() ->
                                    new ResponseStatusException(
                                            HttpStatus.NOT_FOUND,
                                            "Permission not found: "
                                                    + permission.getId()
                                    ));

            result.add(existingPermission);
        }

        return result;
    }
}