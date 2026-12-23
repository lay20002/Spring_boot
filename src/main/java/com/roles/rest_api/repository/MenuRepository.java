package com.roles.rest_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roles.rest_api.entity.MenuEntity;

public interface MenuRepository
        extends JpaRepository<MenuEntity, Integer> {

}
