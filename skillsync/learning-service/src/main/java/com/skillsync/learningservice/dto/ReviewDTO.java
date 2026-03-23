package com.skillsync.learningservice.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ReviewDTO {
    private Long reviewId;
    private Long mentorId;
    private Long userId;
    private Integer rating;
    private String comment;
}
