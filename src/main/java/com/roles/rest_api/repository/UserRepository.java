package com.roles.rest_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roles.rest_api.entity.UserEntity;

public interface UserRepository
        extends JpaRepository<UserEntity, Integer> {

    boolean existsByUsername(String username);
}