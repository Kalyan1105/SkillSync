package com.skillsync.sessionservice.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionRequestDTO {
    private Long mentorId;
    private Long learnerId;
    private LocalDateTime sessionDate;
}
