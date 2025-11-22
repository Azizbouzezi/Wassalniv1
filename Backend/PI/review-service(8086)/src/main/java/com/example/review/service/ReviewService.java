package com.example.review.service;

import com.example.review.dto.CreateReviewRequest;
import com.example.review.entities.Review;

import java.util.List;

public interface ReviewService {
    Review createReview(CreateReviewRequest request);
    List<Review> getReviewsByReviewedUser(Long userId);
    List<Review> getReviewsByReviewer(Long reviewerId);
    List<Review> getReviewsByRide(Long rideId);
    Double getAverageRating(Long userId);
    List<Review> getReviewsByReviewedUserAndType(Long userId, Review.ReviewType type);
}

