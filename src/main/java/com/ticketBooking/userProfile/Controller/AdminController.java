package com.ticketBooking.userProfile.Controller;

import com.ticketBooking.userProfile.Dto.CreateAdminResponse;
import com.ticketBooking.userProfile.Dto.CreateOwnerRequest;
import com.ticketBooking.userProfile.Dto.CreateOwnerResponse;
import com.ticketBooking.userProfile.Dto.UserRequest;
import com.ticketBooking.userProfile.ExceptionHandler.AccessDeniedException;
import com.ticketBooking.userProfile.Service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/users")
@Slf4j
public class AdminController {

    private final UserService userService;

    @Autowired
    public AdminController(UserService userService){
        this.userService=userService;
    }


    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CreateAdminResponse> createAdmin(@RequestBody UserRequest user){
       try {
           Authentication auth = SecurityContextHolder.getContext().getAuthentication();
           if (auth == null || !auth.getAuthorities().stream()
                   .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
               throw new AccessDeniedException("Only ADMIN users can access this endpoint");
           }

           log.info("Create Admin :{}", user.getUserEmail());
           CreateAdminResponse createAdminResponse = userService.createAdmin(user);
           return new ResponseEntity<>(createAdminResponse, HttpStatus.CREATED);
       }
       catch (AccessDeniedException e){
           log.error("Access denied: {}", e.getMessage());
           throw e;
       }
       catch (Exception e){
           log.error("Error creating admin: {}", e.getMessage());
           throw new RuntimeException("Error creating admin: " + e.getMessage());
       }
    }


    @PostMapping("/create-owner")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CreateOwnerResponse> createOwner(@RequestBody CreateOwnerRequest user){
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth == null || !auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
                throw new AccessDeniedException("Only ADMIN users can access this endpoint");
            }

            log.info("Create Owner :{}", user.getUserEmail());
            log.info("Auth :{}", auth.getAuthorities());
            CreateOwnerResponse createOwnerResponse = userService.createOwner(user);
            return new ResponseEntity<>(createOwnerResponse, HttpStatus.CREATED);
        }
        catch (AccessDeniedException e){
            log.error("Access denied: {}", e.getMessage());
            throw e;
        }
        catch (Exception e){
            log.error("Error creating owner: {}", e.getMessage());
            throw new RuntimeException("Error creating owner: " + e.getMessage());
        }
    }


}
