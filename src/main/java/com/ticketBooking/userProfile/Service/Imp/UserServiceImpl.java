package com.ticketBooking.userProfile.Service.Imp;

import com.ticketBooking.userProfile.Mapper.UserMapper;
import com.ticketBooking.userProfile.Model.User;
import com.ticketBooking.userProfile.Repo.UserRepo;
import com.ticketBooking.userProfile.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    public  final UserRepo userRepo;

    @Autowired
    public  UserMapper userMapper;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public Long getUserId(User user) {
        User userDet = userRepo.findByEmail(user.getEmail());
        Long userId;
         if(userDet == null ){
             User userDetails  = userRepo.save(user);
             userId = userDetails.getId();
         }
         else{
             userId = userDet.getId();
         }
        return userId;
    }

    @Override
    public Long getUserIdORCreateUser(String email) {
        User userDet = userRepo.findByEmail(email);
        Long userId;
        if(userDet == null ){
            User user = new User();
            user.setEmail(email);
            String[] name = email.split("@");
            user.setName(name[0]);
            User userDetails  = userRepo.save(user);
            userId = userDetails.getId();
        }
        else{
            userId = userDet.getId();
        }
        return userId;
    }

    @Override
    public void deleteUser(String email) {

    }
}
