package com.ticketBooking.userProfile.Event;

import java.time.LocalDateTime;
import java.util.UUID;

public record OwnerOnboardingRequestedEvent(
        UUID eventId,
        String eventType,
        int eventVersion,
        Long applicationId,
        String applicationNumber,
        String correlationId,
        LocalDateTime requestedAt,
        OwnerDetailsPayload ownerDetails
) {
}