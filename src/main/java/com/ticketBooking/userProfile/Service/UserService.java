package com.ticketBooking.userProfile.Service;

import com.ticketBooking.userProfile.Model.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

public Long getUserId(User user);

public Long getUserIdORCreateUser(String email);

public void deleteUser(String email);
}
