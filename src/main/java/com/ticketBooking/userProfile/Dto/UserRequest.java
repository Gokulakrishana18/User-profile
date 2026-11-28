package com.ticketBooking.userProfile.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class UserRequest {
    private Long  userId;
    private String userEmail;
    private String passWord;
    private String name;

}
