package com.roles.rest_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roles.rest_api.entity.PermissionEntity;

public interface PermissionRepository
        extends JpaRepository<PermissionEntity, Integer> {

}