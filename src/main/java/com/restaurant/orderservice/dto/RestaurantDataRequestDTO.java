package com.restaurant.orderservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalTime;

public class RestaurantDataRequestDTO {
    private @NotNull(
            message = "Restaurant name cannot be null"
    ) @NotBlank(
            message = "Restaurant name cannot be blank"
    ) @Size(
            min = 2,
            max = 100,
            message = "Restaurant name must be between 2 and 100 characters"
    ) String name;
    private @NotNull(
            message = "Owner name cannot be null"
    ) @NotBlank(
            message = "Owner name cannot be blank"
    ) @Size(
            min = 2,
            max = 100,
            message = "Owner name must be between 2 and 100 characters"
    ) String owner;
    private @NotNull(
            message = "Email cannot be null"
    ) @Email(
            message = "Email should be valid"
    ) String email;
    private @NotNull(
            message = "Phone cannot be null"
    ) @Pattern(
            regexp = "^[+]?[0-9]{10,15}$",
            message = "Phone number should be valid"
    ) String phone;
    private @NotNull(
            message = "Address cannot be null"
    ) @NotBlank(
            message = "Address cannot be blank"
    ) @Size(
            max = 255,
            message = "Address cannot exceed 255 characters"
    ) String address;
    private @NotNull(
            message = "City cannot be null"
    ) @NotBlank(
            message = "City cannot be blank"
    ) @Size(
            max = 50,
            message = "City cannot exceed 50 characters"
    ) String city;
    private @NotNull(
            message = "State cannot be null"
    ) @NotBlank(
            message = "State cannot be blank"
    ) @Size(
            max = 50,
            message = "State cannot exceed 50 characters"
    ) String state;
    private @NotNull(
            message = "Zip code cannot be null"
    ) @Pattern(
            regexp = "^[0-9]{5,10}$",
            message = "Zip code should be valid"
    ) String zipCode;
    private @NotNull(
            message = "GST number cannot be null"
    ) @Pattern(
            regexp = "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[1-9A-Z]{1}[Z]{1}[0-9A-Z]{1}$",
            message = "GST number should be valid (15 characters)"
    ) String gstNo;
    private @NotNull(
            message = "FSSAI license number cannot be null"
    ) @Pattern(
            regexp = "^[0-9]{14}$",
            message = "FSSAI license number should be 14 digits"
    ) String fssaiNo;
    private @Size(
            max = 500,
            message = "Description cannot exceed 500 characters"
    ) String description;
    @JsonFormat(
            pattern = "HH:mm:ss"
    )
    @JsonDeserialize(
            using = LocalTimeDeserializer.class
    )
    @JsonSetter(
            nulls = Nulls.SKIP
    )
    private LocalTime openingTime;
    @JsonFormat(
            pattern = "HH:mm:ss"
    )
    @JsonDeserialize(
            using = LocalTimeDeserializer.class
    )
    @JsonSetter(
            nulls = Nulls.SKIP
    )
    private LocalTime closingTime;
    private @NotNull(
            message = "Service tax percent is required"
    ) @DecimalMin("0.0") @DecimalMax("100.0") Double serviceTaxPercent;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwner() {
        return this.owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return this.state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZipCode() {
        return this.zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getGstNo() {
        return this.gstNo;
    }

    public void setGstNo(String gstNo) {
        this.gstNo = gstNo;
    }

    public String getFssaiNo() {
        return this.fssaiNo;
    }

    public void setFssaiNo(String fssaiNo) {
        this.fssaiNo = fssaiNo;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalTime getOpeningTime() {
        return this.openingTime;
    }

    public void setOpeningTime(LocalTime openingTime) {
        this.openingTime = openingTime;
    }

    public LocalTime getClosingTime() {
        return this.closingTime;
    }

    public void setClosingTime(LocalTime closingTime) {
        this.closingTime = closingTime;
    }

    public Double getServiceTaxPercent() {
        return this.serviceTaxPercent;
    }

    public void setServiceTaxPercent(Double serviceTaxPercent) {
        this.serviceTaxPercent = serviceTaxPercent;
    }

    public String toString() {
        return "RestaurantDataRequestDTO{name='" + this.name + "', owner='" + this.owner + "', email='" + this.email + "', phone='" + this.phone + "', city='" + this.city + "', state='" + this.state + "', gstNo='" + this.gstNo + "', fssaiNo='" + this.fssaiNo + "', serviceTaxPercent='" + this.serviceTaxPercent + "'}";
    }
}

