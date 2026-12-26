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

import com.roles.rest_api.entity.RoleEntity;
import com.roles.rest_api.entity.UserEntity;
import com.roles.rest_api.repository.RoleRepository;
import com.roles.rest_api.repository.UserRepository;
import com.roles.rest_api.service.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    // Constructor Injection
    public UserServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    // 1. Insert
    @Override
    public UserEntity insert(UserEntity user) {

        if (user.getUsername() == null ||
                user.getUsername().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Username is required"
            );
        }

        if (user.getPassword() == null ||
                user.getPassword().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Password is required"
            );
        }

        UserEntity newUser = new UserEntity();

        newUser.setUsername(user.getUsername().trim());
        newUser.setPassword(user.getPassword());

        newUser.setAccountNonExpired(
                user.isAccountNonExpired()
        );

        newUser.setAccountNonLocked(
                user.isAccountNonLocked()
        );

        newUser.setCredentialsNonExpired(
                user.isCredentialsNonExpired()
        );

        newUser.setEnabled(user.isEnabled());

        newUser.setRoles(resolveRoles(user.getRoles()));

        return userRepository.save(newUser);
    }

    // 2. Update
    @Override
    public UserEntity update(int id, UserEntity user) {

        UserEntity existingUser = getDataById(id);

        if (user.getUsername() == null ||
                user.getUsername().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Username is required"
            );
        }

        existingUser.setUsername(user.getUsername().trim());

        // Update password only when provided
        if (user.getPassword() != null &&
                !user.getPassword().isBlank()) {

            existingUser.setPassword(user.getPassword());
        }

        existingUser.setAccountNonExpired(
                user.isAccountNonExpired()
        );

        existingUser.setAccountNonLocked(
                user.isAccountNonLocked()
        );

        existingUser.setCredentialsNonExpired(
                user.isCredentialsNonExpired()
        );

        existingUser.setEnabled(user.isEnabled());

        existingUser.setRoles(
                resolveRoles(user.getRoles())
        );

        return userRepository.save(existingUser);
    }

    // 3. Get Data By ID
    @Override
    public UserEntity getDataById(int id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found: " + id
                        ));
    }

    // 4. Get All Data
    @Override
    public List<UserEntity> getAllData() {

        return userRepository.findAll();
    }

    // 5. Get Data Pagination
    @Override
    public Page<UserEntity> getDataPagination(
            int page, int size) {

        if (page < 0 || size <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid page or size"
            );
        }

        return userRepository.findAll(
                PageRequest.of(page, size)
        );
    }

    // 6. Get All Data Role By User ID
    @Override
    public Set<RoleEntity> getAllDataRoleByUserId(
            int userId) {

        UserEntity user = getDataById(userId);

        return new HashSet<>(user.getRoles());
    }

    // Helper: Validate Existing Roles
    private Set<RoleEntity> resolveRoles(
            Set<RoleEntity> roles) {

        Set<RoleEntity> result = new HashSet<>();

        if (roles == null) {
            return result;
        }

        for (RoleEntity role : roles) {

            if (role == null) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Role is required"
                );
            }

            Integer roleId = role.getId();

            if (roleId == null || roleId <= 0) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid Role ID"
                );
            }

            RoleEntity existingRole =
                    roleRepository.findById(roleId)
                            .orElseThrow(() ->
                                    new ResponseStatusException(
                                            HttpStatus.NOT_FOUND,
                                            "Role not found: " + roleId
                                    ));

            result.add(existingRole);
        }

        return result;
    }
}