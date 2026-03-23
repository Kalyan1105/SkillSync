package com.skillsync.learningservice.service;

import com.skillsync.learningservice.dto.ReviewDTO;
import com.skillsync.learningservice.entity.Review;
import com.skillsync.learningservice.feign.UserServiceClient;
import com.skillsync.learningservice.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserServiceClient userServiceClient;

    public ReviewDTO addReview(ReviewDTO dto) {
        // Optional: validate mentor exists via Feign
        userServiceClient.getUserById(dto.getMentorId());

        Review review = Review.builder()
                .mentorId(dto.getMentorId())
                .userId(dto.getUserId())
                .rating(dto.getRating())
                .comment(dto.getComment())
                .build();
        return toDTO(reviewRepository.save(review));
    }

    public List<ReviewDTO> getReviewsByMentor(Long mentorId) {
        return reviewRepository.findByMentorId(mentorId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ReviewDTO toDTO(Review review) {
        return ReviewDTO.builder()
                .reviewId(review.getReviewId())
                .mentorId(review.getMentorId())
                .userId(review.getUserId())
                .rating(review.getRating())
                .comment(review.getComment())
                .build();
    }
}
