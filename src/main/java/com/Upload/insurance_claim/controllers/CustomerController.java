package com.Upload.insurance_claim.controllers;

import com.Upload.insurance_claim.model.Customer;
import com.Upload.insurance_claim.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/customers")
@Tag(name = "customer api",description = "api for returning the customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }

    @GetMapping("/{id}")
    public Optional<Customer> getCustomerById(@PathVariable Long id)
    {
        return customerService.getCustomerByID(id);
    }

    @PostMapping
    public ResponseEntity<Customer>addCustomer(@RequestBody Customer customer)
    {
        Customer savedCustomer = customerService.createCustomer( customer);
        return ResponseEntity.ok().body(savedCustomer);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers()
    {
        List<Customer>customers = customerService.getAllCustomers();
        return ResponseEntity.ok().body(customers);
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<?> deleteCustomerById(@PathVariable Long id)
    {
        Customer customer = customerService.deleteCustomerById(id);
        return ResponseEntity.noContent().build();

    }

}
