package com.ticketBooking.userProfile.Dto;

import com.ticketBooking.userProfile.Enum.Position;
import com.ticketBooking.userProfile.Enum.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOwnerResponse {
    private Long userId;
    private String name;
    private String email;
    private Role role;
    private Position position;
}

