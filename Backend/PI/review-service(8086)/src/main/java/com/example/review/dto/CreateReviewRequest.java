package com.example.review.dto;

import com.example.review.entities.Review;
import lombok.Data;

@Data
public class CreateReviewRequest {
    private Long reviewerId;
    private Long reviewedId;
    private Long rideId;
    private Integer rating; // 1-5
    private String comment;
    private Review.ReviewType type; // DRIVER or PASSENGER
}

