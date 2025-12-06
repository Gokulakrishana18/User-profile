package com.ticketBooking.userProfile.Controller;

import com.ticketBooking.userProfile.Model.User;
import com.ticketBooking.userProfile.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/userProfile")
public class UserController {

    private final UserService userService;

    public UserController (UserService userService){
        this.userService = userService ;
    }

    @PostMapping("/")
    public ResponseEntity<Long> createUser(@Valid @RequestBody  User user){
        Long responseBody = userService.getUserId(user);
        return new ResponseEntity<>(responseBody,HttpStatus.CREATED);
    }

    @PostMapping("/{email}")
    public ResponseEntity<Long> createUserByEmail(@PathVariable String email){
        Long responseBody = userService.getUserIdORCreateUser(email);
        return new ResponseEntity<>(responseBody,HttpStatus.OK);
    }
}
