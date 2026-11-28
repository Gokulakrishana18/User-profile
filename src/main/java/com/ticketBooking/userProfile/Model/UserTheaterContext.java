package com.ticketBooking.userProfile.Model;

import com.ticketBooking.userProfile.Enum.Position;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "UserTheaterContext")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserTheaterContext {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

   @Column(name ="theater_id")
    private Long theaterId;

   @Enumerated(EnumType.STRING)
   @Column(name="position")
   private Position position;
}
