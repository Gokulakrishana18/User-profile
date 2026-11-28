package com.ticketBooking.userProfile.Service;

import com.ticketBooking.userProfile.Dto.*;
import com.ticketBooking.userProfile.Model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

public Long getUserId(User user);

public CreateAdminResponse createAdmin(UserRequest user);

public CreateOwnerResponse createOwner(CreateOwnerRequest user);

public UserDetailsResponse createUser(UserRequest user);

public CreateOwnerResponse createManager(UserRequest user);

public Long getUserIdORCreateUser(String email);

public List<Long> getTheaterIdByUser(Long userId);

}
