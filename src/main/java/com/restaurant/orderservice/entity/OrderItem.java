package com.restaurant.orderservice.entity;

import com.restaurant.orderservice.enums.OrderItemStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    @JsonIgnore
    private Order order;

    @Column(name = "menu_item_id", nullable = false)
    private Long menuItemId;


    @Column(name = "item_name", nullable = false)
    private String itemName;


    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "item_status", nullable = false)
    private OrderItemStatus itemStatus = OrderItemStatus.RECEIVED;

    @Column(name = "amount", precision = 10, scale = 2)
    private BigDecimal amount;

    @PrePersist
    public void prePersist() {
        if (itemStatus == null) {
            itemStatus = OrderItemStatus.RECEIVED;
        }
        if (amount == null) {
            amount = BigDecimal.ZERO;
        }
    }
}
