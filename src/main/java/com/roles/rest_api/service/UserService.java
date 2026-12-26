package com.roles.rest_api.service;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;

import com.roles.rest_api.entity.RoleEntity;
import com.roles.rest_api.entity.UserEntity;

public interface UserService {

    UserEntity insert(UserEntity user);

    UserEntity update(int id, UserEntity user);

    UserEntity getDataById(int id);

    List<UserEntity> getAllData();

    Page<UserEntity> getDataPagination(int page, int size);

    Set<RoleEntity> getAllDataRoleByUserId(int userId);

    void delete(int id);
}