package com.restaurant.orderservice.dto;

import java.math.BigDecimal;

public class MenuItemResponseDTO {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    private Boolean availability;
    private Boolean isVeg;

    public MenuItemResponseDTO() {
    }

    public MenuItemResponseDTO(Long id, String name, String description, BigDecimal price, String category, Boolean availability, Boolean isVeg) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.availability = availability;
        this.isVeg = isVeg;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Boolean getAvailability() {
        return this.availability;
    }

    public void setAvailability(Boolean availability) {
        this.availability = availability;
    }

    public Boolean getIsVeg() {
        return this.isVeg;
    }

    public void setIsVeg(Boolean isVeg) {
        this.isVeg = isVeg;
    }

    public String toString() {
        Long var10000 = this.id;
        return "MenuItemResponseDTO{id=" + var10000 + ", name='" + this.name + "', description='" + this.description + "', price=" + String.valueOf(this.price) + ", category='" + this.category + "', availability=" + this.availability + ", isVeg=" + this.isVeg + "}";
    }
}
