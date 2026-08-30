package com.Upload.insurance_claim.repository;

import com.Upload.insurance_claim.model.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository  extends JpaRepository<Claim,Long> {
}
