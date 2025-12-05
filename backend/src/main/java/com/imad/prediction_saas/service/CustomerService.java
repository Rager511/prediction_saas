package com.imad.prediction_saas.service;

import com.imad.prediction_saas.dto.CustomerRequest;
import com.imad.prediction_saas.dto.CustomerResponse;
import com.imad.prediction_saas.entity.Customer;
import com.imad.prediction_saas.exception.ResourceNotFoundException;
import com.imad.prediction_saas.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public List<CustomerResponse> getAllCustomers() {
        return repo.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public CustomerResponse getCustomer(Long id) {
        Customer customer = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));
        return toDto(customer);
    }

    public CustomerResponse createCustomer(CustomerRequest request) {
        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPlanType(request.getPlanType());
        customer.setMrr(request.getMrr());
        return toDto(repo.save(customer));
    }

    public CustomerResponse updateCustomer(Long id, CustomerRequest request) {
        Customer existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));

        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setPlanType(request.getPlanType());
        existing.setMrr(request.getMrr());
        return toDto(repo.save(existing));
    }

    public void deleteCustomer(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Customer not found with ID: " + id);
        }
        repo.deleteById(id);
    }

    private CustomerResponse toDto(Customer customer) {
        CustomerResponse dto = new CustomerResponse();
        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setPlanType(customer.getPlanType());
        dto.setMrr(customer.getMrr());
        return dto;
    }
}
