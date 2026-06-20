package com.faciladmin.sales.infrastructure.persistence;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "sale_items", schema = "sales")
public class SaleItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "product_id", nullable = false)
    private UUID productId;

    private int quantity;

    @Column(name = "unit_price")
    private BigDecimal unitPrice;

    protected SaleItemEntity() {
    }
}
