package com.ticketBooking.userProfile.Service.Imp;

import com.ticketBooking.userProfile.Config.PasswordUtil;
import com.ticketBooking.userProfile.Dto.*;
import com.ticketBooking.userProfile.Enum.Position;
import com.ticketBooking.userProfile.Enum.Role;
import com.ticketBooking.userProfile.ExceptionHandler.AccessDeniedException;
import com.ticketBooking.userProfile.ExceptionHandler.BadRequestException;
import com.ticketBooking.userProfile.Mapper.UserMapper;
import com.ticketBooking.userProfile.Model.User;
import com.ticketBooking.userProfile.Model.UserRole;
import com.ticketBooking.userProfile.Model.UserTheaterContext;
import com.ticketBooking.userProfile.Repo.UserRepo;
import com.ticketBooking.userProfile.Repo.UserRoleRepo;
import com.ticketBooking.userProfile.Repo.UserTheaterContextRepo;
import com.ticketBooking.userProfile.Service.UserService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    public final UserRepo userRepo;

    private final UserRoleRepo userRoleRepo;

    private final UserTheaterContextRepo userTheaterContextRepo;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserMapper userMapper;

    public UserServiceImpl(UserRepo userRepo, UserRoleRepo userRoleRepo, UserTheaterContextRepo userTheaterContextRepo,
                           PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.userRoleRepo = userRoleRepo;
        this.userTheaterContextRepo = userTheaterContextRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Long getUserId(User user) {
        Optional<User> userDet = userRepo.findByEmail(user.getEmail());
        Long userId;
        if (userDet.isEmpty()) {
            User userDetails = userRepo.save(user);
            userId = userDetails.getId();
        } else {
            userId = userDet.get().getId();
        }
        return userId;
    }


    @Override
    @Transactional
    public CreateAdminResponse createAdmin(UserRequest userDetails) {
        CreateAdminResponse createAdminResponse = new CreateAdminResponse();
        User user = new User();
        user.setName(userDetails.getName());
        user.setEmail(userDetails.getUserEmail());
        user.setPassword(passwordEncoder.encode(userDetails.getPassWord()));
        user = userRepo.save(user);

        UserRole userRole = new UserRole();
        userRole.setUserId(user.getId());
        userRole.setRole(Role.ADMIN);
        userRole = userRoleRepo.save(userRole);
        createAdminResponse.setUserId(user.getId());
        createAdminResponse.setEmail(user.getEmail());
        createAdminResponse.setName(user.getName());
        createAdminResponse.setRole(userRole.getRole());
        return createAdminResponse;
    }

    @Override
  //  @Transactional
    public CreateOwnerResponse createOwner(CreateOwnerRequest userDetails) {
        log.info("UserDetails :",userDetails.getUserEmail(), userDetails.getName());
        Optional<User> userCheck = userRepo.findByEmail(userDetails.getUserEmail());
        User user = new User();
        if (userCheck.isPresent()) {
            user = userCheck.get();
            log.info("Updating already existing user :{}", user.getEmail());
            if(userRoleRepo.existsById(user.getId())){
                UserRole userRole = new UserRole();
                userRole.setUserId(user.getId());
                userRole.setRole(Role.STAFF);
                userRoleRepo.save(userRole);
            }
            log.info("UserId: {}", user.getId());
            log.info("TheaterId: {}", userDetails.getTheaterId());
            log.info("Position: {}", Position.MANAGER);
            UserTheaterContext userTheaterContext = new UserTheaterContext();
            userTheaterContext.setUserId(user.getId());
            userTheaterContext.setTheaterId(userDetails.getTheaterId());
            userTheaterContext.setPosition(Position.OWNER);
            userTheaterContextRepo.save(userTheaterContext);
        } else {
            user.setName(userDetails.getName());
            user.setEmail(userDetails.getUserEmail());
            user.setPassword(passwordEncoder.encode(userDetails.getPassWord()));
            user = userRepo.save(user);
            UserRole userRole = new UserRole();
            userRole.setUserId(user.getId());
            userRole.setRole(Role.STAFF);
            userRoleRepo.save(userRole);

//            UserTheaterContext userTheaterContext = new UserTheaterContext();
//            userTheaterContext.setUserId(user.getId());
//            userTheaterContext.setTheaterId(userDetails.getTheaterId());
//            userTheaterContext.setPosition(Position.OWNER);
//            userTheaterContextRepo.save(userTheaterContext);
        }
        return new CreateOwnerResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                Role.STAFF,
                Position.OWNER
        );
    }

    @Override
    public UserDetailsResponse createUser(UserRequest user) {
        return null;
    }

    @Override
    //@Transactional
    public CreateOwnerResponse createManager(UserRequest request) {

//        Authentication auth =
//                SecurityContextHolder.getContext().getAuthentication();

        //Long currentUserId = Long.valueOf(auth.getName());
        Long currentUserId = 1L;

//        boolean isSystemAdmin =
//                userRoleRepo.existsByIdAndRole(
//                        currentUserId, Role.ADMIN);

//        boolean isOwner =
//                userTheaterContextRepo.existsByUserIdAndTheaterIdAndPosition(
//                        currentUserId,
//                        request.getTheaterId(),
//                        Position.OWNER
//                );

        Optional<UserTheaterContext> isOwner =
                userTheaterContextRepo.findById(
                        currentUserId
                );

        if (isOwner.get().getPosition().equals(Position.OWNER)) {
            throw new AccessDeniedException(
                    "Only theater owner can create manager");
        }

        if (userRepo.existsByEmail(request.getUserEmail())) {
            throw new BadRequestException("Email already registered");
        }

        // 1. Create user
        User manager = new User();
        manager.setName(request.getName());
        manager.setEmail(request.getUserEmail());
        manager.setPassword(
                passwordEncoder.encode(request.getPassWord()));
        manager.setIsStatus(true);
        manager = userRepo.save(manager);

        UserRole userRole = new UserRole();
        userRole.setUserId(manager.getId());
        userRole.setRole(Role.STAFF);
        // 2. Assign STAFF role
        userRoleRepo.save(userRole);

        // 3. Assign MANAGER position (theater-scoped)
        UserTheaterContext userTheaterContext = new UserTheaterContext();
        userTheaterContext.setUserId(manager.getId());
        userTheaterContext.setTheaterId(null);
        userTheaterContext.setPosition(Position.MANAGER);
        userTheaterContextRepo.save(userTheaterContext);

        return new CreateOwnerResponse(
                manager.getId(),
                manager.getName(),
                manager.getEmail(),
                Role.STAFF,
                Position.MANAGER
        );
    }

    @Override
   // @Transactional
    public Long getUserIdORCreateUser(String email) {

        return userRepo.findByEmail(email)
                .map(User::getId)
                .orElseGet(() -> createInternalUser(email));
    }

    @Override
    public List<Long> getTheaterIdByUser(Long userId) {
       List<Long> theaterIdList = userTheaterContextRepo.getTheaterIdByUser(userId);
        return theaterIdList;
    }

    private Long createInternalUser(String email) {

        log.info("Creating internal user for email: {}", email);

        User user = new User();
        user.setEmail(email);
        user.setName(email.split("@")[0]);
        user.setIsStatus(true);

        // 🔐 generate + hash random password
        String rawPassword = PasswordUtil.generateRandomPassword();
        user.setPassword(passwordEncoder.encode(rawPassword));

        User savedUser = userRepo.save(user);

        log.info("Internal user created with id: {}", savedUser.getId());

        return savedUser.getId();
    }
}


