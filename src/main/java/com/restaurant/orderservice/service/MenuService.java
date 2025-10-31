package com.restaurant.orderservice.service;

import com.restaurant.orderservice.entity.MenuItem;
import com.restaurant.orderservice.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final MenuItemRepository menuItemRepository;

    // Fetch all menu items
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }
}
