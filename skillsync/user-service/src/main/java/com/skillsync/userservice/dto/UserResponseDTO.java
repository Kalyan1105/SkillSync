package com.skillsync.userservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {
    private Long userId;
    private String name;
    private String email;
    private String role;
    private String skills;
    private Integer experience;
    private Boolean isMentorApproved;
}
