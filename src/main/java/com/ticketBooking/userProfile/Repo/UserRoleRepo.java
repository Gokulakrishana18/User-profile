package com.ticketBooking.userProfile.Repo;

import com.ticketBooking.userProfile.Enum.Role;
import com.ticketBooking.userProfile.Model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRoleRepo extends JpaRepository<UserRole, Long> {

    boolean existsById(Long userId);

    @Query("select ur.role from UserRole ur where ur.userId = :userId")
    List<Role> findRolesByUserId(@Param("userId") Long userId);


}
