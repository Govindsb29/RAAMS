package com.restaurant.orderservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class RestaurantDataResponseDTO {
    private Long id;
    private String name;
    private String owner;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String gstNo;
    private String fssaiNo;
    private String description;
    @JsonFormat(
            pattern = "HH:mm:ss"
    )
    private LocalTime openingTime;
    @JsonFormat(
            pattern = "HH:mm:ss"
    )
    private LocalTime closingTime;
    @JsonFormat(
            pattern = "yyyy-MM-dd HH:mm:ss"
    )
    private LocalDateTime registrationDate;
    private Double serviceTaxPercent;

    public RestaurantDataResponseDTO() {
    }

    public RestaurantDataResponseDTO(Long id, String name, String owner, String email, String phone, String address, String city, String state, String zipCode, String gstNo, String fssaiNo, String description, LocalTime openingTime, LocalTime closingTime, LocalDateTime registrationDate, Double serviceTaxPercent) {
        this.id = id;
        this.name = name;
        this.owner = owner;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.gstNo = gstNo;
        this.fssaiNo = fssaiNo;
        this.description = description;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.registrationDate = registrationDate;
        this.serviceTaxPercent = serviceTaxPercent;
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

    public LocalDateTime getRegistrationDate() {
        return this.registrationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    public Double getServiceTaxPercent() {
        return this.serviceTaxPercent;
    }

    public void setServiceTaxPercent(Double serviceTaxPercent) {
        this.serviceTaxPercent = serviceTaxPercent;
    }

    public String toString() {
        return "RestaurantDataResponseDTO{id=" + this.id + ", name='" + this.name + "', owner='" + this.owner + "', email='" + this.email + "', phone='" + this.phone + "', city='" + this.city + "', state='" + this.state + "', gstNo='" + this.gstNo + "', fssaiNo='" + this.fssaiNo + "', serviceTaxPercent='" + this.serviceTaxPercent + "'}";
    }
}
