package com.ticketBooking.userProfile.Controller;


import com.ticketBooking.userProfile.Config.JwtService;
import com.ticketBooking.userProfile.Dto.*;
import com.ticketBooking.userProfile.Enum.Role;
import com.ticketBooking.userProfile.ExceptionHandler.BadRequestException;
import com.ticketBooking.userProfile.Model.User;
import com.ticketBooking.userProfile.Model.UserRole;
import com.ticketBooking.userProfile.Repo.UserRepo;
import com.ticketBooking.userProfile.Repo.UserRoleRepo;
import com.ticketBooking.userProfile.Service.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/public/users")
public class UserController {

    private final UserService userService;

    public  final UserRepo userRepo;

    public final UserRoleRepo userRoleRepo;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public UserController (UserService userService, UserRepo userRepo,
                            UserRoleRepo userRoleRepo,PasswordEncoder passwordEncoder,
                           JwtService jwtService){
        this.userService = userService ;
        this.userRepo = userRepo;
        this.userRoleRepo = userRoleRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/auth/login")
    public TokenResponse login(@RequestBody LoginRequest req) {

        log.info("Login attempt for email: {}", req.getEmail());
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new BadRequestException("Invalid credentials"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new BadRequestException("Invalid credentials");
        }
       Long userId = user.getId();
        List<Role> roles = userRoleRepo.findRolesByUserId(userId);

        log.info("User {} authenticated successfully with roles: {}", req.getEmail(), roles);

       String token = jwtService.generateToken(user.getId(), roles);
        //String token =null;

        return new TokenResponse(token, "Bearer", 3600, roles.toString() );
    }
    @PostMapping("/auth/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest req) {

        if (userRepo.existsByEmail(req.getEmail())) {
            throw new BadRequestException("Email already registered");
        }

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setIsStatus(true);

        user = userRepo.save(user);
 UserRole userRole = new UserRole();
 userRole.setUserId(user.getId());
 userRole.setRole( Role.USER);
        userRoleRepo.save(userRole);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


}
