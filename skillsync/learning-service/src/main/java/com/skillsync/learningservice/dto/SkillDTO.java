package com.skillsync.learningservice.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class SkillDTO {
    private Long skillId;
    private String name;
}
