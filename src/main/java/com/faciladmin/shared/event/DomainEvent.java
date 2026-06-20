package com.faciladmin.shared.event;

import java.time.Instant;
import java.util.UUID;

/**
 * Marker contract for all domain events published via Spring Events.
 */
public interface DomainEvent {

    UUID eventId();

    Instant occurredOn();

    String tenantId();
}
