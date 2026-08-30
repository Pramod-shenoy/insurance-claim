package com.Upload.insurance_claim.dto;

public record SimilarCase(
        String caseId,
        String claimType,
        String description,
        double claimedAmount,
        double similarityScore
) {
}