package com.ticketBooking.userProfile.Controller;

import com.ticketBooking.userProfile.Dto.CreateOwnerResponse;
import com.ticketBooking.userProfile.Dto.UserRequest;
import com.ticketBooking.userProfile.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/staff")
public class StaffController {

    private final UserService userService;

    @Autowired
    public StaffController(UserService userService){
        this.userService=userService;
    }


    @PostMapping("/create-manager")
    public ResponseEntity<CreateOwnerResponse> CreateManager(@RequestBody UserRequest userRequest){
        CreateOwnerResponse createOwnerResponse = userService.createManager(userRequest);
        return new ResponseEntity(createOwnerResponse, HttpStatus.CREATED);
    }
}
