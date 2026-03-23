package com.skillsync.learningservice.controller;

import com.skillsync.learningservice.dto.ReviewDTO;
import com.skillsync.learningservice.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ResponseEntity<ReviewDTO> addReview(@RequestBody ReviewDTO dto) {
        return ResponseEntity.ok(reviewService.addReview(dto));
    }

    @GetMapping("/mentor/{id}")
    public ResponseEntity<List<ReviewDTO>> getReviewsByMentor(@PathVariable Long id) {
        return ResponseEntity.ok(reviewService.getReviewsByMentor(id));
    }
}
