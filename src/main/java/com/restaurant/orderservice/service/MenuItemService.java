package com.restaurant.orderservice.service;



import com.restaurant.orderservice.dto.MenuItemRequestDTO;
import com.restaurant.orderservice.dto.MenuItemResponseDTO;
import com.restaurant.orderservice.dto.MenuItemUpdateDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MenuItemService {
    Page<MenuItemResponseDTO> findAll(Pageable pageable);

    MenuItemResponseDTO findById(Long id);

    MenuItemResponseDTO create(MenuItemRequestDTO requestDTO);

    MenuItemResponseDTO update(Long id, MenuItemUpdateDTO updateDTO);

    void deleteById(Long id);

    Page<MenuItemResponseDTO> getAllWithFilters(Boolean isVeg, String category, Boolean availability, Pageable pageable);
}
