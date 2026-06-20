package com.faciladmin.shared.event;

import java.time.Instant;
import java.util.UUID;

/**
 * Convenience base class implementing common DomainEvent metadata.
 */
public abstract class AbstractDomainEvent implements DomainEvent {

    private final UUID eventId = UUID.randomUUID();
    private final Instant occurredOn = Instant.now();
    private final String tenantId;

    protected AbstractDomainEvent(String tenantId) {
        this.tenantId = tenantId;
    }

    @Override
    public UUID eventId() {
        return eventId;
    }

    @Override
    public Instant occurredOn() {
        return occurredOn;
    }

    @Override
    public String tenantId() {
        return tenantId;
    }
}
