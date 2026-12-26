package com.roles.rest_api.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.roles.rest_api.entity.PermissionEntity;
import com.roles.rest_api.repository.PermissionRepository;
import com.roles.rest_api.repository.RoleRepository;
import com.roles.rest_api.service.PermissionService;

@Service
@Transactional
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;

    // Constructor Injection
    public PermissionServiceImpl(
            PermissionRepository permissionRepository,
            RoleRepository roleRepository) {

        this.permissionRepository = permissionRepository;
        this.roleRepository = roleRepository;
    }

    // 1. Insert
    @Override
    public PermissionEntity insert(PermissionEntity permission) {

        validateName(permission.getName());

        PermissionEntity newPermission = new PermissionEntity();

        newPermission.setName(permission.getName().trim());
        newPermission.setDescription(permission.getDescription());

        return permissionRepository.save(newPermission);
    }

    // 2. Update
    @Override
    public PermissionEntity update(
            int id, PermissionEntity permission) {

        PermissionEntity existingPermission = getDataById(id);

        validateName(permission.getName());

        existingPermission.setName(permission.getName().trim());

        existingPermission.setDescription(
                permission.getDescription()
        );

        return permissionRepository.save(existingPermission);
    }

    // 3. Get Data By ID
    @Override
    public PermissionEntity getDataById(int id) {

        return permissionRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Permission not found: " + id
                        ));
    }

    // 4. Get All Data
    @Override
    public List<PermissionEntity> getAllData() {

        return permissionRepository.findAll();
    }

    // 5. Pagination
    @Override
    public Page<PermissionEntity> getDataPagination(
            int page, int size) {

        if (page < 0 || size <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid page or size"
            );
        }

        return permissionRepository.findAll(
                PageRequest.of(page, size)
        );
    }

    // 6. Delete
    @Override
    public void delete(int id) {

        PermissionEntity permission = getDataById(id);

        if (roleRepository.existsByPermissions_Id(id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Permission is assigned to roles"
            );
        }

        permissionRepository.delete(permission);
    }

    // Helper: Validate Name
    private void validateName(String name) {

        if (name == null || name.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Permission name is required"
            );
        }
    }
}