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

    // Insert
    @Override
    public UserEntity insert(UserEntity user) {

        if (user.getId() != null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Do not provide ID when creating a user"
            );
        }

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

        user.setRoles(new HashSet<>());

        return userRepository.save(user);
    }

    // Update
    @Override
    public UserEntity update(int id, UserEntity user) {

        UserEntity existingUser = getDataById(id);

        existingUser.setNickName(user.getNickName());
        existingUser.setUsername(user.getUsername());
        existingUser.setEnabled(user.isEnabled());

        existingUser.setAccountNonExpired(
            user.isAccountNonExpired()
        );

        existingUser.setAccountNonLocked(
            user.isAccountNonLocked()
        );

        existingUser.setCredentialsNonExpired(
            user.isCredentialsNonExpired()
        );

        return userRepository.save(existingUser);
    }

    // Get by ID
    @Override
    public UserEntity getDataById(int id) {

        return userRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "User not found: " + id
            ));
    }

    // Get all data
    @Override
    public List<UserEntity> getAllData() {
        return userRepository.findAll();
    }

    // Pagination
    @Override
    public Page<UserEntity> getAllDataWithPagination(
            int page, int size) {

        return userRepository.findAll(
            PageRequest.of(page, size)
        );
    }

    // Get Roles by User ID
    @Override
    public Set<RoleEntity> getRolesByUserId(int userId) {

        UserEntity user = getDataById(userId);

        return new HashSet<>(user.getRoles());
    }

    // Assign Role to User
    @Override
    public UserEntity assignRoleToUser(int userId, int roleId) {

        UserEntity user = getDataById(userId);

        RoleEntity role = roleRepository.findById(roleId)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Role not found: " + roleId
            ));

        user.getRoles().add(role);

        return userRepository.save(user);
    }
}