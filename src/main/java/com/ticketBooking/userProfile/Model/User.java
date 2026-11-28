package com.ticketBooking.userProfile.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;


@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "User_profile")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_Id")
    private Long id;

    @Column(name = "user_name")
    private String name;

    @Column(name = "User_email", unique = true)
    @NotEmpty(message = "Please enter Your email")
    @Email(message = "Please provide proper mail")
    private String email;

    private String password;

    @Column(name="status")
    private boolean IsStatus;

}
