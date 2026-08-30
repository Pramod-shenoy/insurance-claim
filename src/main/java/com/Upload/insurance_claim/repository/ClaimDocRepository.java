package com.Upload.insurance_claim.repository;

import com.Upload.insurance_claim.model.Claim;
import com.Upload.insurance_claim.model.ClaimDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimDocRepository  extends JpaRepository<ClaimDocument,Long> {
    /*
    * save
    * findall
    * findbyid
    * deleteall
    * deletebyid
    * count*/

}
