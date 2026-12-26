package com.roles.rest_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roles.rest_api.entity.RoleEntity;

public interface RoleRepository
        extends JpaRepository<RoleEntity, Integer> {

    boolean existsByPermissions_Id(int permissionId);
}