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
import com.roles.rest_api.service.PermissionService;

@Service
@Transactional
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;

    // Constructor Injection
    public PermissionServiceImpl(
            PermissionRepository permissionRepository) {

        this.permissionRepository = permissionRepository;
    }

    // Insert
    @Override
    public PermissionEntity insert(PermissionEntity permission) {
        return permissionRepository.save(permission);
    }

    // Update
    @Override
    public PermissionEntity update(
            int id, PermissionEntity permission) {

        PermissionEntity existingPermission = getDataById(id);

        existingPermission.setName(permission.getName());
        existingPermission.setDescription(
            permission.getDescription()
        );

        return permissionRepository.save(existingPermission);
    }

    // Get by ID
    @Override
    public PermissionEntity getDataById(int id) {

        return permissionRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Permission not found: " + id
            ));
    }

    // Get all data
    @Override
    public List<PermissionEntity> getAllData() {
        return permissionRepository.findAll();
    }

    // Pagination
    @Override
    public Page<PermissionEntity> getDataPagination(
            int page, int size) {

        return permissionRepository.findAll(
            PageRequest.of(page, size)
        );
    }
}