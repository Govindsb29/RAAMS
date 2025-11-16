package com.restaurant.orderservice.service;

import com.restaurant.orderservice.dto.RestaurantDataRequestDTO;
import com.restaurant.orderservice.dto.RestaurantDataResponseDTO;
import com.restaurant.orderservice.dto.RestaurantDataUpdateDTO;
import com.restaurant.orderservice.entity.RestaurantData;
import com.restaurant.orderservice.exception.RestaurantDataNotFoundException;
import com.restaurant.orderservice.repository.RestaurantDataRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RestaurantDataServiceImpl implements RestaurantDataService {
    private static final Logger logger = LoggerFactory.getLogger(RestaurantDataServiceImpl.class);
    private final RestaurantDataRepository restaurantDataRepository;

    @Autowired
    public RestaurantDataServiceImpl(RestaurantDataRepository restaurantDataRepository) {
        this.restaurantDataRepository = restaurantDataRepository;
    }

    @Transactional(
            readOnly = true
    )
    public RestaurantDataResponseDTO getRestaurantDetails() {
        logger.debug("Getting restaurant details");
        RestaurantData restaurant = (RestaurantData)this.restaurantDataRepository.findFirstRestaurant().orElseThrow(() -> new RestaurantDataNotFoundException("No restaurant profile found. Please create one first."));
        return this.convertToResponseDTO(restaurant);
    }

    public RestaurantDataResponseDTO createRestaurant(RestaurantDataRequestDTO requestDTO) {
        logger.debug("Creating restaurant profile: {}", requestDTO);
        if (this.restaurantDataRepository.countRestaurants() > 0L) {
            throw new IllegalArgumentException("Restaurant profile already exists. Use update instead.");
        } else if (this.restaurantDataRepository.findByEmail(requestDTO.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Restaurant with email " + requestDTO.getEmail() + " already exists");
        } else if (this.restaurantDataRepository.findByGstNo(requestDTO.getGstNo()).isPresent()) {
            throw new IllegalArgumentException("Restaurant with GST number " + requestDTO.getGstNo() + " already exists");
        } else if (this.restaurantDataRepository.findByFssaiNo(requestDTO.getFssaiNo()).isPresent()) {
            throw new IllegalArgumentException("Restaurant with FSSAI number " + requestDTO.getFssaiNo() + " already exists");
        } else {
            RestaurantData restaurant = this.convertToEntity(requestDTO);
            RestaurantData savedRestaurant = (RestaurantData)this.restaurantDataRepository.save(restaurant);
            logger.info("Created restaurant profile with id: {}", savedRestaurant.getId());
            return this.convertToResponseDTO(savedRestaurant);
        }
    }

    public RestaurantDataResponseDTO updateRestaurant(RestaurantDataUpdateDTO updateDTO) {
        logger.debug("Updating restaurant profile: {}", updateDTO);
        RestaurantData existingRestaurant = (RestaurantData)this.restaurantDataRepository.findFirstRestaurant().orElseThrow(() -> new RestaurantDataNotFoundException("No restaurant profile found. Please create one first."));
        if (updateDTO.getEmail() != null && !updateDTO.getEmail().equals(existingRestaurant.getEmail())) {
            this.restaurantDataRepository.findByEmail(updateDTO.getEmail()).ifPresent((restaurant) -> {
                if (!restaurant.getId().equals(existingRestaurant.getId())) {
                    throw new IllegalArgumentException("Email " + updateDTO.getEmail() + " is already in use");
                }
            });
        }

        if (updateDTO.getGstNo() != null && !updateDTO.getGstNo().equals(existingRestaurant.getGstNo())) {
            this.restaurantDataRepository.findByGstNo(updateDTO.getGstNo()).ifPresent((restaurant) -> {
                if (!restaurant.getId().equals(existingRestaurant.getId())) {
                    throw new IllegalArgumentException("GST number " + updateDTO.getGstNo() + " is already in use");
                }
            });
        }

        if (updateDTO.getFssaiNo() != null && !updateDTO.getFssaiNo().equals(existingRestaurant.getFssaiNo())) {
            this.restaurantDataRepository.findByFssaiNo(updateDTO.getFssaiNo()).ifPresent((restaurant) -> {
                if (!restaurant.getId().equals(existingRestaurant.getId())) {
                    throw new IllegalArgumentException("FSSAI number " + updateDTO.getFssaiNo() + " is already in use");
                }
            });
        }

        this.updateEntityFromUpdateDTO(existingRestaurant, updateDTO);
        RestaurantData updatedRestaurant = (RestaurantData)this.restaurantDataRepository.save(existingRestaurant);
        logger.info("Updated restaurant profile with id: {}", updatedRestaurant.getId());
        return this.convertToResponseDTO(updatedRestaurant);
    }

    @Transactional(
            readOnly = true
    )
    public boolean restaurantExists() {
        return this.restaurantDataRepository.countRestaurants() > 0L;
    }

    private RestaurantDataResponseDTO convertToResponseDTO(RestaurantData restaurant) {
        return new RestaurantDataResponseDTO(restaurant.getId(), restaurant.getName(), restaurant.getOwner(), restaurant.getEmail(), restaurant.getPhone(), restaurant.getAddress(), restaurant.getCity(), restaurant.getState(), restaurant.getZipCode(), restaurant.getGstNo(), restaurant.getFssaiNo(), restaurant.getDescription(), restaurant.getOpeningTime(), restaurant.getClosingTime(), restaurant.getRegistrationDate(), restaurant.getServiceTaxPercent());
    }

    private RestaurantData convertToEntity(RestaurantDataRequestDTO requestDTO) {
        return new RestaurantData(requestDTO.getName(), requestDTO.getOwner(), requestDTO.getEmail(), requestDTO.getPhone(), requestDTO.getAddress(), requestDTO.getCity(), requestDTO.getState(), requestDTO.getZipCode(), requestDTO.getGstNo(), requestDTO.getFssaiNo(), requestDTO.getDescription(), requestDTO.getOpeningTime(), requestDTO.getClosingTime(), requestDTO.getServiceTaxPercent());
    }

    private void updateEntityFromUpdateDTO(RestaurantData restaurant, RestaurantDataUpdateDTO updateDTO) {
        if (updateDTO.getName() != null && !updateDTO.getName().trim().isEmpty()) {
            restaurant.setName(updateDTO.getName().trim());
            logger.debug("Updating name to: {}", updateDTO.getName());
        }

        if (updateDTO.getOwner() != null && !updateDTO.getOwner().trim().isEmpty()) {
            restaurant.setOwner(updateDTO.getOwner().trim());
            logger.debug("Updating owner to: {}", updateDTO.getOwner());
        }

        if (updateDTO.getEmail() != null && !updateDTO.getEmail().trim().isEmpty()) {
            restaurant.setEmail(updateDTO.getEmail().trim());
            logger.debug("Updating email to: {}", updateDTO.getEmail());
        }

        if (updateDTO.getPhone() != null && !updateDTO.getPhone().trim().isEmpty()) {
            restaurant.setPhone(updateDTO.getPhone().trim());
            logger.debug("Updating phone to: {}", updateDTO.getPhone());
        }

        if (updateDTO.getAddress() != null && !updateDTO.getAddress().trim().isEmpty()) {
            restaurant.setAddress(updateDTO.getAddress().trim());
            logger.debug("Updating address to: {}", updateDTO.getAddress());
        }

        if (updateDTO.getCity() != null && !updateDTO.getCity().trim().isEmpty()) {
            restaurant.setCity(updateDTO.getCity().trim());
            logger.debug("Updating city to: {}", updateDTO.getCity());
        }

        if (updateDTO.getState() != null && !updateDTO.getState().trim().isEmpty()) {
            restaurant.setState(updateDTO.getState().trim());
            logger.debug("Updating state to: {}", updateDTO.getState());
        }

        if (updateDTO.getZipCode() != null && !updateDTO.getZipCode().trim().isEmpty()) {
            restaurant.setZipCode(updateDTO.getZipCode().trim());
            logger.debug("Updating zip code to: {}", updateDTO.getZipCode());
        }

        if (updateDTO.getGstNo() != null && !updateDTO.getGstNo().trim().isEmpty()) {
            restaurant.setGstNo(updateDTO.getGstNo().trim());
            logger.debug("Updating GST number to: {}", updateDTO.getGstNo());
        }

        if (updateDTO.getFssaiNo() != null && !updateDTO.getFssaiNo().trim().isEmpty()) {
            restaurant.setFssaiNo(updateDTO.getFssaiNo().trim());
            logger.debug("Updating FSSAI number to: {}", updateDTO.getFssaiNo());
        }

        if (updateDTO.getDescription() != null) {
            restaurant.setDescription(updateDTO.getDescription().trim().isEmpty() ? null : updateDTO.getDescription().trim());
            logger.debug("Updating description to: {}", updateDTO.getDescription());
        }

        if (updateDTO.getOpeningTime() != null) {
            restaurant.setOpeningTime(updateDTO.getOpeningTime());
            logger.debug("Updating opening time to: {}", updateDTO.getOpeningTime());
        }

        if (updateDTO.getClosingTime() != null) {
            restaurant.setClosingTime(updateDTO.getClosingTime());
            logger.debug("Updating closing time to: {}", updateDTO.getClosingTime());
        }

        if (updateDTO.getServiceTaxPercent() != null) {
            restaurant.setServiceTaxPercent(updateDTO.getServiceTaxPercent());
        }

    }
}
