package com.faciladmin.shared.event;

import java.util.UUID;

/**
 * Published when a new product is registered in the inventory module.
 */
public class ProductCreatedEvent extends AbstractDomainEvent {

    private final UUID productId;
    private final String sku;

    public ProductCreatedEvent(String tenantId, UUID productId, String sku) {
        super(tenantId);
        this.productId = productId;
        this.sku = sku;
    }

    public UUID getProductId() {
        return productId;
    }

    public String getSku() {
        return sku;
    }
}
