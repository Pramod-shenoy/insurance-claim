package com.Upload.insurance_claim.service;

import com.Upload.insurance_claim.model.ClaimComment;
import com.Upload.insurance_claim.repository.ClaimCommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClaimCommentService {

    private final ClaimCommentRepository claimCommentRepository;

    public ClaimCommentService(
            ClaimCommentRepository claimCommentRepository) {

        this.claimCommentRepository = claimCommentRepository;
    }

    public ClaimComment createComment(ClaimComment comment) {
        return claimCommentRepository.save(comment);
    }

    public Optional<ClaimComment> getCommentById(Long id) {
        return claimCommentRepository.findById(id);
    }

    public List<ClaimComment> getAllComments() {
        return claimCommentRepository.findAll();
    }

    public void deleteCommentById(Long id) {
        claimCommentRepository.deleteById(id);
    }
}