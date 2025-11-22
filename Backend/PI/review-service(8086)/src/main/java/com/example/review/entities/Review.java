package com.example.review.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long reviewerId; // User who wrote the review
    private Long reviewedId; // User being reviewed
    private Long rideId; // Optional: related ride

    private Integer rating; // 1-5
    private String comment;

    @Enumerated(EnumType.STRING)
    private ReviewType type; // DRIVER or PASSENGER

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum ReviewType {
        DRIVER, // Review about a driver
        PASSENGER // Review about a passenger
    }
}

