package com.ticketBooking.userProfile.Controller;

import com.ticketBooking.userProfile.Model.User;
import com.ticketBooking.userProfile.Repo.UserRepo;
import com.ticketBooking.userProfile.Repo.UserRoleRepo;
import com.ticketBooking.userProfile.Service.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internal/users")
@Slf4j
public class InternalController {

    private final UserService userService;


    public InternalController (UserService userService){
        this.userService = userService ;
    }

    @PostMapping
    public ResponseEntity<Long> createUser(@Valid @RequestBody User user){
        Long responseBody = userService.getUserId(user);
        return new ResponseEntity<>(responseBody, HttpStatus.CREATED);
    }

    @PostMapping("/email/{email}")
    public ResponseEntity<Long> createUserByEmail(@PathVariable String email){
        log.info("Email {}:",email);
        Long responseBody = userService.getUserIdORCreateUser(email);
        return new ResponseEntity<>(responseBody,HttpStatus.OK);
    }

    @GetMapping("/userId/{userId}")
    public ResponseEntity<List<Long>> createUserByEmail(@PathVariable Long userId){
        log.info("======Fetching theater id list start:::userId {}:",userId);
        List<Long> responseBody = userService.getTheaterIdByUser(userId);
        return new ResponseEntity<>(responseBody,HttpStatus.OK);
    }


}
