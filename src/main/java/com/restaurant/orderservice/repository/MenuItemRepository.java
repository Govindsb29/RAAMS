/*
package com.raams.menuservice.repository;

import com.raams.menuservice.entity.MenuItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    Page<MenuItem> findByCategory(String category, Pageable pageable);

    Page<MenuItem> findByAvailability(Boolean availability, Pageable pageable);

    Page<MenuItem> findByCategoryAndAvailability(String category, Boolean availability, Pageable pageable);

    @Query("SELECT m FROM MenuItem m WHERE " +
            "(:category IS NULL OR LOWER(m.category) = LOWER(:category)) AND " +
            "(:availability IS NULL OR m.availability = :availability)")
    Page<MenuItem> findByFilters(@Param("category") String category,
                                 @Param("availability") Boolean availability,
                                 Pageable pageable);
}
*/



package com.restaurant.orderservice.repository;

import com.restaurant.orderservice.entity.MenuItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    Page<MenuItem> findByCategory(String category, Pageable pageable);

    Page<MenuItem> findByAvailability(Boolean availability, Pageable pageable);

    Page<MenuItem> findByCategoryAndAvailability(String category, Boolean availability, Pageable pageable);

    // Fixed query to handle null parameters properly (without using LOWER function)
    @Query("SELECT m FROM MenuItem m WHERE " +
            "(:category IS NULL OR m.category = :category) AND " +
            "(:availability IS NULL OR m.availability = :availability)")
    Page<MenuItem> findByFilters(@Param("category") String category,
                                 @Param("availability") Boolean availability,
                                 Pageable pageable);

    // Alternative case-insensitive version using UPPER function with COALESCE
    @Query("SELECT m FROM MenuItem m WHERE " +
            "(:category IS NULL OR UPPER(m.category) = UPPER(COALESCE(:category, m.category))) AND " +
            "(:availability IS NULL OR m.availability = :availability)")
    Page<MenuItem> findByFiltersCaseInsensitive(@Param("category") String category,
                                                @Param("availability") Boolean availability,
                                                Pageable pageable);

    Page<MenuItem> findByIsVeg(Boolean isVeg, Pageable pageable);

    @Query("SELECT m FROM MenuItem m WHERE (:isVeg IS NULL OR m.isVeg = :isVeg) AND (:category IS NULL OR m.category = :category) AND (:availability IS NULL OR m.availability = :availability)")
    Page<MenuItem> findByAllFilters(@Param("isVeg") Boolean isVeg, @Param("category") String category, @Param("availability") Boolean availability, Pageable pageable);
}

