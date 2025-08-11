package com.jpapractice.controller;

import com.jpapractice.dto.ReviewRequest;
import com.jpapractice.dto.ReviewResponse;
import com.jpapractice.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/movies/{movieId}/reviews")
    public ResponseEntity<ReviewResponse> saveReview(
            @RequestBody ReviewRequest request,
            @PathVariable Long movieId
    ) {
        return ResponseEntity.ok(reviewService.save(request, movieId));
    }

    @GetMapping("/movies/{movieId}/reviews")
    public ResponseEntity<List<ReviewResponse>> getAllReviews(
            @PathVariable Long movieId
    ) {
        return ResponseEntity.ok(reviewService.findAll(movieId));
    }

    @GetMapping("/movies/{movieId}/reviews")
    public ResponseEntity<ReviewResponse> getReviews(
            @PathVariable Long reviewId
    ) {
        return ResponseEntity.ok(reviewService.findByReviewId(reviewId));
    }

    @PutMapping("/movies/{movieId}/reviews")
    public ResponseEntity<ReviewResponse> updateReview(
            @PathVariable Long reviewId,
            @RequestBody ReviewRequest reviewRequest
    ) {
        ReviewResponse updateReview = reviewService.updateReview(reviewId, reviewRequest);
        return ResponseEntity.ok(updateReview);
    }
}
