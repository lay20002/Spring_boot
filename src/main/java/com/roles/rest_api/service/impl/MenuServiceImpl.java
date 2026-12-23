package com.roles.rest_api.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.roles.rest_api.entity.MenuEntity;
import com.roles.rest_api.repository.MenuRepository;
import com.roles.rest_api.service.MenuService;

@Service
@Transactional
public class MenuServiceImpl implements MenuService {

    private final MenuRepository menuRepository;

    public MenuServiceImpl(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    // Insert
    @Override
    public MenuEntity insert(MenuEntity menu) {
        return menuRepository.save(menu);
    }

    // Update
    @Override
    public MenuEntity update(int id, MenuEntity menu) {

        MenuEntity existingMenu = getDataById(id);

        existingMenu.setName(menu.getName());
        existingMenu.setPath(menu.getPath());

        return menuRepository.save(existingMenu);
    }

    // Get by ID
    @Override
    public MenuEntity getDataById(int id) {

        return menuRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Menu not found: " + id
            ));
    }

    // Get all data
    @Override
    public List<MenuEntity> getAllData() {
        return menuRepository.findAll();
    }

    // Pagination
    @Override
    public Page<MenuEntity> getDataPagination(int page, int size) {

        return menuRepository.findAll(
            PageRequest.of(page, size)
        );
    }
}