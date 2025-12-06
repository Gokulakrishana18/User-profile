package com.ticketBooking.userProfile.Mapper;

import com.ticketBooking.userProfile.Model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User userMapper(User user){
        User userDetails = new User();
        userDetails.setName(user.getName());
        userDetails.setEmail(user.getEmail());
       // userDetails.setPassword(user.getPassword());
        return userDetails;
    }
}
