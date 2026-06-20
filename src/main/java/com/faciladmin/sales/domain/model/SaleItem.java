package com.faciladmin.sales.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public class SaleItem {

    private final UUID productId;
    private final int quantity;
    private final BigDecimal unitPrice;

    public SaleItem(UUID productId, int quantity, BigDecimal unitPrice) {
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public UUID getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}
