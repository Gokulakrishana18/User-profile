package com.ticketBooking.userProfile.Dto;

import com.ticketBooking.userProfile.Enum.Position;
import com.ticketBooking.userProfile.Enum.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateAdminResponse {

    private Long userId;
    private String name;
    private Role role;
    private String email;
}
