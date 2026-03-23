package com.skillsync.learningservice.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class GroupDTO {
    private Long groupId;
    private String name;
    private String description;
    private Long createdBy;
}
