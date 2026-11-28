package com.ticketBooking.userProfile.Dto;

import com.ticketBooking.userProfile.Enum.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetailsResponse {

    private Long userId;
    private String userName;
    private String userEmail;
    private Role role;
}
