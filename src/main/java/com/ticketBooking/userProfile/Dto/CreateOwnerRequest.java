package com.ticketBooking.userProfile.Dto;

import lombok.Data;

@Data
public class CreateOwnerRequest extends UserRequest {
    private Long  theaterId;
}
