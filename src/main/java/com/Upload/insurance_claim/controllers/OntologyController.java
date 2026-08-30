package com.Upload.insurance_claim.controllers;
import com.Upload.insurance_claim.dto.OntologyConcept;
import com.Upload.insurance_claim.dto.OntologyFact;
import com.Upload.insurance_claim.dto.SimilarCase;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ontology")
@Tag(
        name = "Ontology API",
        description = "Endpoints for querying and traversing the ontology"
)
public class OntologyController {

    @GetMapping("/concepts")
    @Operation(
            summary = "return all the concepts",
            description = "Endpoint for retreiving all the ontolofy concepts "
    )
    public List<OntologyConcept> getAllconcepts() {

        //Later service will be called here(MockData)
        // TODO: Replace with OntologyService call

        return List.of(
                new OntologyConcept(
                        "http://insurance.com/ontology/Claim",
                        "Claim",
                        "Represents an insurance claim",
                        "http://insurance.com/ontology/InsuranceEntity",
                        List.of(
                                "claimNumber",
                                "incidentDate",
                                "description",
                                "claimedAmount",
                                "status"
                        )
                ),
                new OntologyConcept(
                        "http://insurance.com/ontology/policy",
                        "Policy",
                        "Represents the insurance claim",
                        "http://insurance.com/ontology/PolicyEntity",
                        List.of(
                                "PolicyId",
                                "PolicyNumber",
                                "StartDate",
                                "Enddate"

                        )
                ),
                new OntologyConcept(
                        "http://insurance.com/ontology/case",
                        "Case",
                        "Represents the Case",
                        "http://insurance.com/ontology/CaseEntity",
                        List.of(
                                "CaseId",
                                "Caseumber",
                                "CaseOpenedDate",
                                "CaseEnddate"

                        )
                )


        );
    }

    @GetMapping("/concepts/{iri}")
    @Operation(
            summary = "Get ontology concept",
            description = "Retrieves an ontology concept using its IRI"
    )
    public ResponseEntity<OntologyConcept> getConcept(
            @PathVariable String iri) {

        if ("Claim".equalsIgnoreCase(iri)) {

            OntologyConcept claim = new OntologyConcept(
                    "http://insurance.com/ontology/Claim",
                    "Claim",
                    "Represents an insurance claim",
                    "http://insurance.com/ontology/InsuranceEntity",
                    List.of(
                            "claimNumber",
                            "incidentDate",
                            "description",
                            "claimedAmount",
                            "status"
                    )
            );

            return ResponseEntity.ok(claim);
        }

        if ("Policy".equalsIgnoreCase(iri)) {

            OntologyConcept policy = new OntologyConcept(
                    "http://insurance.com/ontology/Policy",
                    "Policy",
                    "Represents an insurance policy",
                    "http://insurance.com/ontology/InsuranceEntity",
                    List.of(
                            "policyNumber",
                            "policyType",
                            "startDate",
                            "endDate"
                    )
            );

            return ResponseEntity.ok(policy);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/concepts/{iri}/facts")
    @Operation(
            summary = "Get concept facts",
            description = "Retrieves facts associated with an ontology concept"
    )
    public ResponseEntity<String> getConceptFacts(
            @PathVariable String iri) {

        // TODO: Replace with OntologyService call
        List<OntologyFact> facts = List.of(

                new OntologyFact(
                        "Claim",
                        "hasProperty",
                        "claimNumber"
                ),

                new OntologyFact(
                        "Claim",
                        "hasProperty",
                        "incidentDate"
                ),

                new OntologyFact(
                        "Claim",
                        "hasProperty",
                        "description"
                ),

                new OntologyFact(
                        "Claim",
                        "hasProperty",
                        "claimedAmount"
                ),

                new OntologyFact(
                        "Claim",
                        "hasProperty",
                        "status"
                ),

                new OntologyFact(
                        "Claim",
                        "belongsTo",
                        "Policy"
                ),

                new OntologyFact(
                        "Claim",
                        "associatedWith",
                        "Policyholder"
                )
        );

        // TODO: Replace with OntologyService call
        return ResponseEntity.ok("Facts requested for: " + iri);
    }

    @GetMapping("/concepts/{iri}/ancestors")
    @Operation(
            summary = "Get concept ancestors",
            description = "Retrieves ancestor concepts in the ontology hierarchy"
    )
    public ResponseEntity<List<OntologyConcept>> getAncestors(
            @PathVariable String iri) {

        // TODO: Replace with OntologyService call
        if ("Claim".equalsIgnoreCase(iri)) {

            List<OntologyConcept> ancestors = List.of(

                    new OntologyConcept(
                            "http://insurance.com/ontology/InsuranceEntity",
                            "InsuranceEntity",
                            "Base concept for insurance-related entities",
                            null,
                            List.of()
                    ),

                    new OntologyConcept(
                            "http://insurance.com/ontology/BusinessEntity",
                            "BusinessEntity",
                            "Represents a business entity",
                            "http://insurance.com/ontology/InsuranceEntity",
                            List.of()
                    )
            );

            return ResponseEntity.ok(ancestors);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/concepts/{iri}/descendants")
    @Operation(
            summary = "Get concept descendants",
            description = "Retrieves descendant concepts in the ontology hierarchy"
    )
    public ResponseEntity<List<OntologyConcept>> getDescendants(
            @PathVariable String iri) {

        // TODO: Replace with OntologyService call
        if ("InsuranceEntity".equalsIgnoreCase(iri)) {

            List<OntologyConcept> descendants = List.of(

                    new OntologyConcept(
                            "http://insurance.com/ontology/Policy",
                            "Policy",
                            "Represents an insurance policy",
                            "http://insurance.com/ontology/InsuranceEntity",
                            List.of(
                                    "policyNumber",
                                    "policyType",
                                    "startDate",
                                    "endDate"
                            )
                    ),

                    new OntologyConcept(
                            "http://insurance.com/ontology/Claim",
                            "Claim",
                            "Represents an insurance claim",
                            "http://insurance.com/ontology/InsuranceEntity",
                            List.of(
                                    "claimNumber",
                                    "incidentDate",
                                    "description",
                                    "claimedAmount",
                                    "status"
                            )
                    ),

                    new OntologyConcept(
                            "http://insurance.com/ontology/Policyholder",
                            "Policyholder",
                            "Represents the owner of an insurance policy",
                            "http://insurance.com/ontology/InsuranceEntity",
                            List.of(
                                    "name",
                                    "email",
                                    "phone"
                            )
                    )
            );

            return ResponseEntity.ok(descendants);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/concepts/resolve")
    @Operation(
            summary = "Resolve ontology concept",
            description = "Resolves a human-readable term to matching ontology concepts"
    )
    public ResponseEntity<List<OntologyConcept>> resolveConcept(
            @RequestParam String term) {

        // TODO: Replace with OntologyService call
        if ("claim".equalsIgnoreCase(term)
                || "insurance claim".equalsIgnoreCase(term)) {

            List<OntologyConcept> concepts = List.of(

                    new OntologyConcept(
                            "http://insurance.com/ontology/Claim",
                            "Claim",
                            "Represents an insurance claim",
                            "http://insurance.com/ontology/InsuranceEntity",
                            List.of(
                                    "claimNumber",
                                    "incidentDate",
                                    "description",
                                    "claimedAmount",
                                    "status"
                            )
                    )
            );

            return ResponseEntity.ok(concepts);
        }

        if ("policy".equalsIgnoreCase(term)) {

            List<OntologyConcept> concepts = List.of(

                    new OntologyConcept(
                            "http://insurance.com/ontology/Policy",
                            "Policy",
                            "Represents an insurance policy",
                            "http://insurance.com/ontology/InsuranceEntity",
                            List.of(
                                    "policyNumber",
                                    "policyType",
                                    "startDate",
                                    "endDate"
                            )
                    )
            );

            return ResponseEntity.ok(concepts);
        }

        if ("policyholder".equalsIgnoreCase(term)
                || "customer".equalsIgnoreCase(term)) {

            List<OntologyConcept> concepts = List.of(

                    new OntologyConcept(
                            "http://insurance.com/ontology/Policyholder",
                            "Policyholder",
                            "Represents the owner of an insurance policy",
                            "http://insurance.com/ontology/Party",
                            List.of(
                                    "name",
                                    "email",
                                    "phone"
                            )
                    )
            );

            return ResponseEntity.ok(concepts);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/cases/similar")
    @Operation(
            summary = "Find similar cases",
            description = "Retrieves cases that are semantically similar to the requested case"
    )
    public ResponseEntity<List<SimilarCase>> findSimilarCases(
            @RequestParam String caseId) {

        // TODO: Replace with OntologyService call
        if ("CLM-101".equalsIgnoreCase(caseId)) {

            List<SimilarCase> cases = List.of(

                    new SimilarCase(
                            "CLM-201",
                            "Vehicle Damage",
                            "Vehicle damaged in a road accident",
                            4800.00,
                            0.94
                    ),

                    new SimilarCase(
                            "CLM-305",
                            "Vehicle Damage",
                            "Car collision resulting in front bumper damage",
                            5200.00,
                            0.89
                    ),

                    new SimilarCase(
                            "CLM-412",
                            "Vehicle Accident",
                            "Vehicle involved in an accident with body damage",
                            5500.00,
                            0.86
                    )
            );

            return ResponseEntity.ok(cases);
        }


        if ("CLM-201".equalsIgnoreCase(caseId)) {

            List<SimilarCase> cases1 = List.of(

                    new SimilarCase(
                            "CLM-501",
                            "Medical Expense",
                            "Hospitalization due to a serious illness requiring surgery",
                            18500.00,
                            0.93
                    ),

                    new SimilarCase(
                            "CLM-527",
                            "Medical Expense",
                            "Patient admitted to hospital for surgery and post-operative treatment",
                            21000.00,
                            0.89
                    ),

                    new SimilarCase(
                            "CLM-589",
                            "Medical Treatment",
                            "Hospital treatment involving surgery and several days of recovery",
                            19200.00,
                            0.85
                    ),

                    new SimilarCase(
                            "CLM-614",
                            "Hospitalization",
                            "Insured person hospitalized for a major medical procedure",
                            22500.00,
                            0.82
                    )
            );

            return ResponseEntity.ok(cases1);
        }


        return ResponseEntity.notFound().build();
    }

    @GetMapping("/roles/reviewer")
    @Operation(
            summary = "Get reviewer roles",
            description = "Retrieves ontology roles applicable to case reviewers"
    )
    public ResponseEntity<List<String>> getReviewerRoles() {

        // TODO: Replace with OntologyService call
        List<String> roles = List.of(
                "ClaimReviewer",
                "SeniorClaimReviewer",
                "ClaimsManager",
                "FraudInvestigator",
                "MedicalClaimReviewer"
        );

        return ResponseEntity.ok(roles);
    }
}
