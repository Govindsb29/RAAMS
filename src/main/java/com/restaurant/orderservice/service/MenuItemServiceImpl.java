package com.restaurant.orderservice.service;

import com.restaurant.orderservice.dto.MenuItemRequestDTO;
import com.restaurant.orderservice.dto.MenuItemResponseDTO;
import com.restaurant.orderservice.dto.MenuItemUpdateDTO;
import com.restaurant.orderservice.entity.MenuItem;
import com.restaurant.orderservice.exception.MenuItemNotFoundException;
import com.restaurant.orderservice.repository.MenuItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MenuItemServiceImpl implements MenuItemService {
    private static final Logger logger = LoggerFactory.getLogger(MenuItemServiceImpl.class);
    private final MenuItemRepository menuItemRepository;

    @Autowired
    public MenuItemServiceImpl(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    @Transactional(
            readOnly = true
    )
    public Page<MenuItemResponseDTO> findAll(Pageable pageable) {
        logger.debug("Finding all menu items pageable: {}", pageable);
        Page<MenuItem> menuItems = this.menuItemRepository.findAll(pageable);
        return menuItems.map(this::convertToResponseDTO);
    }

    @Transactional(
            readOnly = true
    )
    public MenuItemResponseDTO findById(Long id) {
        logger.debug("Finding menu item by id: {}", id);
        MenuItem menuItem = (MenuItem)this.menuItemRepository.findById(id).orElseThrow(() -> new MenuItemNotFoundException("Menu item not found with id: " + id));
        return this.convertToResponseDTO(menuItem);
    }

    public MenuItemResponseDTO create(MenuItemRequestDTO requestDTO) {
        logger.debug("Creating menu item: {}", requestDTO);
        MenuItem menuItem = this.convertToEntity(requestDTO);
        MenuItem savedMenuItem = (MenuItem)this.menuItemRepository.save(menuItem);
        logger.info("Created menu item with id: {}", savedMenuItem.getId());
        return this.convertToResponseDTO(savedMenuItem);
    }

    public MenuItemResponseDTO update(Long id, MenuItemUpdateDTO updateDTO) {
        logger.debug("Updating menu item with id: {}", id);
        MenuItem existingMenuItem = (MenuItem)this.menuItemRepository.findById(id).orElseThrow(() -> new MenuItemNotFoundException("Menu item not found with id: " + id));
        this.updateEntityFromUpdateDTO(existingMenuItem, updateDTO);
        MenuItem updatedMenuItem = (MenuItem)this.menuItemRepository.save(existingMenuItem);
        logger.info("Updated menu item with id: {}", updatedMenuItem.getId());
        return this.convertToResponseDTO(updatedMenuItem);
    }

    public void deleteById(Long id) {
        logger.debug("Deleting menu item with id: {}", id);
        if (!this.menuItemRepository.existsById(id)) {
            throw new MenuItemNotFoundException("Menu item not found with id: " + id);
        } else {
            this.menuItemRepository.deleteById(id);
            logger.info("Deleted menu item with id: {}", id);
        }
    }

    @Transactional(
            readOnly = true
    )
    public Page<MenuItemResponseDTO> getAllWithFilters(Boolean isVeg, String category, Boolean availability, Pageable pageable) {
        logger.debug("Getting menu items with filters - isVeg: {}, category: {}, availability: {}", new Object[]{isVeg, category, availability});
        String cleanCategory = category != null && category.trim().isEmpty() ? null : category;
        Page<MenuItem> menuItems;
        if (isVeg == null && cleanCategory == null && availability == null) {
            menuItems = this.menuItemRepository.findAll(pageable);
        } else {
            menuItems = this.menuItemRepository.findByAllFilters(isVeg, cleanCategory, availability, pageable);
        }

        return menuItems.map(this::convertToResponseDTO);
    }

    private MenuItemResponseDTO convertToResponseDTO(MenuItem menuItem) {
        return new MenuItemResponseDTO(menuItem.getId(), menuItem.getName(), menuItem.getDescription(), menuItem.getPrice(), menuItem.getCategory(), menuItem.getAvailability(), menuItem.getIsVeg());
    }

    private MenuItem convertToEntity(MenuItemRequestDTO requestDTO) {
        return new MenuItem(requestDTO.getName(), requestDTO.getDescription(), requestDTO.getPrice(), requestDTO.getCategory(), requestDTO.getAvailability(), requestDTO.getIsVeg());
    }

    private void updateEntityFromUpdateDTO(MenuItem menuItem, MenuItemUpdateDTO updateDTO) {
        if (updateDTO.getName() != null && !updateDTO.getName().trim().isEmpty()) {
            menuItem.setName(updateDTO.getName().trim());
            logger.debug("Updated name to {}", updateDTO.getName());
        }

        if (updateDTO.getDescription() != null) {
            menuItem.setDescription(updateDTO.getDescription().trim().isEmpty() ? null : updateDTO.getDescription().trim());
            logger.debug("Updated description");
        }

        if (updateDTO.getPrice() != null) {
            menuItem.setPrice(updateDTO.getPrice());
            logger.debug("Updated price to {}", updateDTO.getPrice());
        }

        if (updateDTO.getCategory() != null && !updateDTO.getCategory().trim().isEmpty()) {
            menuItem.setCategory(updateDTO.getCategory().trim());
            logger.debug("Updated category to {}", updateDTO.getCategory());
        }

        if (updateDTO.getAvailability() != null) {
            menuItem.setAvailability(updateDTO.getAvailability());
            logger.debug("Updated availability to {}", updateDTO.getAvailability());
        }

        if (updateDTO.getIsVeg() != null) {
            menuItem.setIsVeg(updateDTO.getIsVeg());
            logger.debug("Updated isVeg to {}", updateDTO.getIsVeg());
        }

    }
}
