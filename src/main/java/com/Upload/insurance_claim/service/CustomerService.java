package com.Upload.insurance_claim.service;

import com.Upload.insurance_claim.model.Customer;
import com.Upload.insurance_claim.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository)
    {
        this.customerRepository = customerRepository;

    }

    public Optional<Customer>getCustomerByID(Long id)
    {
        return  customerRepository.findById(id);
    }

    public Customer createCustomer(Customer customer)
    {
        return  customerRepository.save(customer);
    }

    public List<Customer>getAllCustomers()
    {
        return customerRepository.findAll();
    }

    public Customer deleteCustomerById(long id)
    {
        customerRepository.deleteById(id);
        return null;
    }
    public void deleteCustomers()
    {
        customerRepository.deleteAll();
    }




}
