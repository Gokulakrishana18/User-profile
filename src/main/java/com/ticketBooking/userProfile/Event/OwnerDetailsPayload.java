package com.ticketBooking.userProfile.Event;

public record OwnerDetailsPayload(
        String name,
        String userEmail
) {}