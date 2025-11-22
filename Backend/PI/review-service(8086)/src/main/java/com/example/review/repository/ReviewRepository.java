package com.example.review.repository;

import com.example.review.entities.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByReviewedId(Long reviewedId);
    List<Review> findByReviewerId(Long reviewerId);
    List<Review> findByRideId(Long rideId);
    List<Review> findByReviewedIdAndType(Long reviewedId, Review.ReviewType type);
}

