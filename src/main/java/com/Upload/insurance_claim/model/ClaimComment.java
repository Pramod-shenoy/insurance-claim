package com.Upload.insurance_claim.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "claim_comments")
public class ClaimComment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public ClaimComment() {
    }

    // Getters and Setters
}