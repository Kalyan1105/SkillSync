package com.skillsync.sessionservice.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SessionResponseDTO {
    private Long sessionId;
    private Long mentorId;
    private Long learnerId;
    private LocalDateTime sessionDate;
    private String status;
}
