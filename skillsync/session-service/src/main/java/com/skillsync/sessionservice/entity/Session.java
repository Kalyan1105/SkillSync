package com.skillsync.sessionservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sessionId;

    private Long mentorId;

    private Long learnerId;

    private LocalDateTime sessionDate;

    private String status; // REQUESTED, ACCEPTED, REJECTED, COMPLETED, CANCELLED
}
