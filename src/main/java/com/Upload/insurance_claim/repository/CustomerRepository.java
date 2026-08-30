package com.Upload.insurance_claim.repository;

import com.Upload.insurance_claim.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    /*save
    * findbyId
    * findAll
    * deleteById
    * deleteAll
    * count*/
}
