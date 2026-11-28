package com.ticketBooking.userProfile.Repo;

import com.ticketBooking.userProfile.Enum.Position;
import com.ticketBooking.userProfile.Model.UserTheaterContext;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

import static com.ticketBooking.userProfile.Enum.Position.OWNER;

@Repository
public interface UserTheaterContextRepo extends JpaRepository<UserTheaterContext,Long> {

    //currentUserId,request.getTheaterId(),Position.OWNER

    UserTheaterContext existsByUserIdAndPosition(Long currentUserId,Position Position);

    @Query("""
            select us.theaterId
            from UserTheaterContext us
            where us.userId=:id
            """)
    List<Long> getTheaterIdByUser(Long id);
}
