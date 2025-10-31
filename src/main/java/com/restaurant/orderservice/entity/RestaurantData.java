package com.restaurant.orderservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

@Entity
@Table(name = "restaurant_data")
public class RestaurantData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Restaurant name cannot be null")
    @NotBlank(message = "Restaurant name cannot be blank")
    @Size(min = 2, max = 100, message = "Restaurant name must be between 2 and 100 characters")
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull(message = "Owner name cannot be null")
    @NotBlank(message = "Owner name cannot be blank")
    @Size(min = 2, max = 100, message = "Owner name must be between 2 and 100 characters")
    @Column(name = "owner", nullable = false)
    private String owner;

    @NotNull(message = "Email cannot be null")
    @Email(message = "Email should be valid")
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @NotNull(message = "Phone cannot be null")
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Phone number should be valid")
    @Column(name = "phone", nullable = false)
    private String phone;

    @NotNull(message = "Address cannot be null")
    @NotBlank(message = "Address cannot be blank")
    @Size(max = 255, message = "Address cannot exceed 255 characters")
    @Column(name = "address", nullable = false)
    private String address;

    @NotNull(message = "City cannot be null")
    @NotBlank(message = "City cannot be blank")
    @Size(max = 50, message = "City cannot exceed 50 characters")
    @Column(name = "city", nullable = false)
    private String city;

    @NotNull(message = "State cannot be null")
    @NotBlank(message = "State cannot be blank")
    @Size(max = 50, message = "State cannot exceed 50 characters")
    @Column(name = "state", nullable = false)
    private String state;

    @NotNull(message = "Zip code cannot be null")
    @Pattern(regexp = "^[0-9]{5,10}$", message = "Zip code should be valid")
    @Column(name = "zip_code", nullable = false)
    private String zipCode;

    @NotNull(message = "GST number cannot be null")
    @Pattern(regexp = "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[1-9A-Z]{1}[Z]{1}[0-9A-Z]{1}$",
            message = "GST number should be valid (15 characters)")
    @Column(name = "gst_no", nullable = false, unique = true)
    private String gstNo;

    @NotNull(message = "FSSAI license number cannot be null")
    @Pattern(regexp = "^[0-9]{14}$",
            message = "FSSAI license number should be 14 digits")
    @Column(name = "fssai_no", nullable = false, unique = true)
    private String fssaiNo;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    @Column(name = "description")
    private String description;

    @Column(name = "opening_time")
    private LocalTime openingTime;

    @Column(name = "closing_time")
    private LocalTime closingTime;

    @Column(name = "registration_date", nullable = false)
    private LocalDateTime registrationDate;

    @NotNull(message = "Service tax percent is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Service tax percent must be >= 0")
    @DecimalMax(value = "100.0", inclusive = true, message = "Service tax percent must be <= 100")
    @Column(name = "service_tax_percent", nullable = false)
    private Double serviceTaxPercent = 0.0;

    public RestaurantData() {
        this.registrationDate = LocalDateTime.now();
    }

    public RestaurantData(String name, String owner, String email, String phone, String address,
                          String city, String state, String zipCode, String gstNo, String fssaiNo,
                          String description, LocalTime openingTime, LocalTime closingTime,
                          Double serviceTaxPercent) {
        this();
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
        this.serviceTaxPercent = serviceTaxPercent;
    }

    // Getters and setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }

    public String getGstNo() { return gstNo; }
    public void setGstNo(String gstNo) { this.gstNo = gstNo; }

    public String getFssaiNo() { return fssaiNo; }
    public void setFssaiNo(String fssaiNo) { this.fssaiNo = fssaiNo; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalTime getOpeningTime() { return openingTime; }
    public void setOpeningTime(LocalTime openingTime) { this.openingTime = openingTime; }

    public LocalTime getClosingTime() { return closingTime; }
    public void setClosingTime(LocalTime closingTime) { this.closingTime = closingTime; }

    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }

    public Double getServiceTaxPercent() { return serviceTaxPercent; }
    public void setServiceTaxPercent(Double serviceTaxPercent) { this.serviceTaxPercent = serviceTaxPercent; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RestaurantData)) return false;
        RestaurantData that = (RestaurantData) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }


@Override
    public String toString() {
        return "RestaurantData{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", owner='" + owner + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", gstNo='" + gstNo + '\'' +
                ", fssaiNo='" + fssaiNo + '\'' +
                ", serviceTaxPercent='" + serviceTaxPercent + '\'' +
                '}';
    }
}
