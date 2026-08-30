package com.Upload.insurance_claim.dto;

import java.util.List;

public record OntologyConcept(
        String iri,
        String name,
        String description,
        String parent,
        List<String> properties
) {
}