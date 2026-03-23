package com.skillsync.userservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;

    private String role; // ROLE_LEARNER, ROLE_MENTOR, ROLE_ADMIN

    private String skills; // comma-separated

    private Integer experience;

    private Boolean isMentorApproved = false;
}
