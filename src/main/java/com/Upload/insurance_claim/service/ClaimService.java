package com.Upload.insurance_claim.service;
import com.Upload.insurance_claim.model.Claim;
import com.Upload.insurance_claim.repository.ClaimRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClaimService {
    private ClaimRepository claimRepository;

    public ClaimService(ClaimRepository claimRepository){
        this.claimRepository = claimRepository;
    }

    public Optional<Claim> getClaimbyId(Long id)
    {
        return claimRepository.findById(id);
    }
    public List<Claim>getAllClaims()
    {
        return  claimRepository.findAll();
    }
    public Claim save(Claim claim)
    {
        return  claimRepository.save(claim);
    }
    public Claim deleteById(Long id)
    {
        claimRepository.deleteById(id);
        return null;
    }


}
