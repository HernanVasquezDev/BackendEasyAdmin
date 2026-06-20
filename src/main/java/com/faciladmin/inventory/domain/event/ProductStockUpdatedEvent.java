package com.faciladmin.inventory.domain.event;

import com.faciladmin.shared.event.AbstractDomainEvent;

import java.util.UUID;

public class ProductStockUpdatedEvent extends AbstractDomainEvent {

    private final UUID productId;
    private final int newQuantity;

    public ProductStockUpdatedEvent(String tenantId, UUID productId, int newQuantity) {
        super(tenantId);
        this.productId = productId;
        this.newQuantity = newQuantity;
    }

    public UUID getProductId() {
        return productId;
    }

    public int getNewQuantity() {
        return newQuantity;
    }
}
