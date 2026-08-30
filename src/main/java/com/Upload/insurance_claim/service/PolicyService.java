package com.Upload.insurance_claim.service;

import com.Upload.insurance_claim.model.Policy;
import com.Upload.insurance_claim.repository.PolicyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PolicyService {

    private PolicyRepository policyRepository;

    public PolicyService(PolicyRepository policyRepository)
    {
        this.policyRepository = policyRepository;
    }

    public Policy createPolicy(Policy policy)
    {
        return policyRepository.save(policy);
    }
    public Optional<Policy>findPolicyById(long id)
    {
        return policyRepository.findById(id);
    }
    public List<Policy> findAllPolicy()
    {
        return policyRepository.findAll();
    }
    public void deleteCustomerById(long id)
    {
        policyRepository.deleteById(id);
    }
    public  void deleteAllPolicy()
    {
        policyRepository.deleteAll();
    }
}
