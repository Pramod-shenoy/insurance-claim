package com.Upload.insurance_claim.repository;

import com.Upload.insurance_claim.model.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository extends JpaRepository<Policy,Long> {
}
