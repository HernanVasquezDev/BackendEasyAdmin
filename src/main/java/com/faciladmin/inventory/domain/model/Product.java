package com.faciladmin.inventory.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public class Product {

    private final UUID id;
    private final String tenantId;
    private String sku;
    private String name;
    private String category;
    private BigDecimal unitCost;
    private BigDecimal unitPrice;
    private int stockQuantity;
    private int minStockThreshold;

    public Product(UUID id, String tenantId, String sku, String name, String category,
                   BigDecimal unitCost, BigDecimal unitPrice, int stockQuantity, int minStockThreshold) {
        this.id = id;
        this.tenantId = tenantId;
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.unitCost = unitCost;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
        this.minStockThreshold = minStockThreshold;
    }

    public UUID getId() {
        return id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public int getMinStockThreshold() {
        return minStockThreshold;
    }
}
