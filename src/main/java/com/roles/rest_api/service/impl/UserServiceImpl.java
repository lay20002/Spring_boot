package com.roles.rest_api.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.roles.rest_api.entity.RoleEntity;
import com.roles.rest_api.entity.UserEntity;
import com.roles.rest_api.repository.UserRepository;
import com.roles.rest_api.service.UserService;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // Constructor Injection
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Insert
    @Override
    public UserEntity insert(UserEntity user) {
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

    // Get data by ID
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
            PageRequest.of(page, size, Sort.by("id"))
        );
    }

    // Get roles by user ID
    @Override
    public Set<RoleEntity> getRolesByUserId(int userId) {

        UserEntity user = getDataById(userId);

        return new HashSet<>(user.getRoles());
    }
}