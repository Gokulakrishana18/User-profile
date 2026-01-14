package com.ticketBooking.userProfile.Controller;

import com.ticketBooking.userProfile.Model.User;
import com.ticketBooking.userProfile.Repo.UserRepo;
import com.ticketBooking.userProfile.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/userProfile")
public class UserController {

    private final UserService userService;

    public  final UserRepo userRepo;

    public UserController (UserService userService, UserRepo userRepo){
        this.userService = userService ;
        this.userRepo = userRepo;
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

    @GetMapping("/id/{id}")
    public ResponseEntity<String>getUserMailById(@PathVariable Long id){
        Optional<User> user =userRepo.findById(id);
        if(user.isPresent()){
            String email = user.get().getEmail();
            return new ResponseEntity<>(email,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("No User Exist",HttpStatus.NOT_FOUND);
        }
    }
}
