package com.Upload.insurance_claim.controllers;

import com.Upload.insurance_claim.model.Claim;
import com.Upload.insurance_claim.model.ClaimDocument;
import com.Upload.insurance_claim.model.Customer;
import com.Upload.insurance_claim.service.ClaimService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Getter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/claims")
@Tag(name = "Claim API",description = "")
public class ClaimController {

    private ClaimService claimService;

    public ClaimController(ClaimService claimService)
    {
        this.claimService = claimService;
    }

    @GetMapping("/{id}")
    public Optional<Claim> getClaimById(@PathVariable Long id)
    {
        return claimService.getClaimbyId(id);
    }

    @PostMapping
    public ResponseEntity<Claim> createClaim(@RequestBody Claim claim)
    {
        Claim savedClaim = claimService.save(claim);
        return  ResponseEntity.ok().body(savedClaim);
    }

    @GetMapping
    public ResponseEntity<List<Claim>>getAllClaims(@RequestBody Claim claim)
    {
        List<Claim>allClaims = claimService.getAllClaims();
        return ResponseEntity.ok().body(allClaims);
    }
    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deleteClaimById(@PathVariable Long id)
    {
        Claim claim = claimService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
