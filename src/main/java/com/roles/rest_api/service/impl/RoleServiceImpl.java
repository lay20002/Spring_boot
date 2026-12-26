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
import com.roles.rest_api.repository.UserRepository;
import com.roles.rest_api.service.RoleService;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;

    // Constructor Injection
    public RoleServiceImpl(
            RoleRepository roleRepository,
            PermissionRepository permissionRepository,
            UserRepository userRepository) {

        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.userRepository = userRepository;
    }

    // 1. Insert
    @Override
    public RoleEntity insert(RoleEntity role) {

        validateName(role.getName());

        RoleEntity newRole = new RoleEntity();

        newRole.setName(role.getName().trim());
        newRole.setDescription(role.getDescription());

        newRole.setPermissions(
                resolvePermissions(role.getPermissions())
        );

        return roleRepository.save(newRole);
    }

    // 2. Update
    @Override
    public RoleEntity update(int id, RoleEntity role) {

        RoleEntity existingRole = getDataById(id);

        validateName(role.getName());

        existingRole.setName(role.getName().trim());
        existingRole.setDescription(role.getDescription());

        existingRole.setPermissions(
                resolvePermissions(role.getPermissions())
        );

        return roleRepository.save(existingRole);
    }

    // 3. Get Data By ID
    @Override
    public RoleEntity getDataById(int id) {

        return roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Role not found: " + id
                        ));
    }

    // 4. Get All Data
    @Override
    public List<RoleEntity> getAllData() {

        return roleRepository.findAll();
    }

    // 5. Pagination
    @Override
    public Page<RoleEntity> getDataPagination(
            int page, int size) {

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

    // 6. Get Permissions By Role ID
    @Override
    public Set<PermissionEntity> getAllDataPermissionByRoleId(
            int roleId) {

        RoleEntity role = getDataById(roleId);

        return new HashSet<>(role.getPermissions());
    }

    // 7. Delete
    @Override
    public void delete(int id) {

        RoleEntity role = getDataById(id);

        if (userRepository.existsByRoles_Id(id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Role is assigned to users"
            );
        }

        role.getPermissions().clear();

        roleRepository.delete(role);
    }

    // Helper: Validate Name
    private void validateName(String name) {

        if (name == null || name.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Role name is required"
            );
        }
    }

    // Helper: Validate Permissions
    private Set<PermissionEntity> resolvePermissions(
            Set<PermissionEntity> permissions) {

        Set<PermissionEntity> result = new HashSet<>();

        if (permissions == null) {
            return result;
        }

        for (PermissionEntity permission : permissions) {

            if (permission == null) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Permission is required"
                );
            }

            Integer permissionId = permission.getId();

            if (permissionId == null || permissionId <= 0) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid Permission ID"
                );
            }

            PermissionEntity existingPermission =
                    permissionRepository.findById(permissionId)
                            .orElseThrow(() ->
                                    new ResponseStatusException(
                                            HttpStatus.NOT_FOUND,
                                            "Permission not found: "
                                                    + permissionId
                                    ));

            result.add(existingPermission);
        }

        return result;
    }
}