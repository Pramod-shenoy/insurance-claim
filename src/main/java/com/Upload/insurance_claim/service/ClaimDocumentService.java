package com.Upload.insurance_claim.service;

import com.Upload.insurance_claim.model.ClaimDocument;
import com.Upload.insurance_claim.repository.ClaimDocRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClaimDocumentService {

    private final ClaimDocRepository claimDocumentRepository;

    public ClaimDocumentService(
            ClaimDocRepository claimDocumentRepository) {

        this.claimDocumentRepository = claimDocumentRepository;
    }

    public ClaimDocument createDocument(ClaimDocument document) {
        return claimDocumentRepository.save(document);
    }

    public Optional<ClaimDocument> getDocumentById(Long id) {
        return claimDocumentRepository.findById(id);
    }

    public List<ClaimDocument> getAllDocuments() {
        return claimDocumentRepository.findAll();
    }

    public void deleteDocumentById(Long id) {
        claimDocumentRepository.deleteById(id);
    }
}