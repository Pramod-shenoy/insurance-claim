package com.Upload.insurance_claim.repository;

import com.Upload.insurance_claim.model.ClaimComment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimCommentRepository  extends JpaRepository<ClaimComment,Long> {
}
