package com.restaurant.orderservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class MenuItemUpdateDTO {
    private @Size(
            min = 2,
            max = 100,
            message = "Name must be between 2 and 100 characters"
    ) String name;
    private @Size(
            max = 500,
            message = "Description cannot exceed 500 characters"
    ) String description;
    private @DecimalMin(
            value = "0.01",
            message = "Price must be greater than 0"
    ) BigDecimal price;
    private @Size(
            min = 2,
            max = 50,
            message = "Category must be between 2 and 50 characters"
    ) String category;
    private Boolean availability;
    private Boolean isVeg;

    public MenuItemUpdateDTO() {
    }

    public MenuItemUpdateDTO(String name, String description, BigDecimal price, String category, Boolean availability, Boolean isVeg) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.availability = availability;
        this.isVeg = isVeg;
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
        String var10000 = this.name;
        return "MenuItemUpdateDTO{, name='" + var10000 + "', description='" + this.description + "', price=" + String.valueOf(this.price) + ", category='" + this.category + "', availability=" + this.availability + ", isVeg=" + this.isVeg + "}";
    }
}
