package com.imad.prediction_saas.service;

import com.imad.prediction_saas.dto.SubscriptionRequest;
import com.imad.prediction_saas.dto.SubscriptionResponse;
import com.imad.prediction_saas.entity.Customer;
import com.imad.prediction_saas.entity.Subscription;
import com.imad.prediction_saas.exception.ResourceNotFoundException;
import com.imad.prediction_saas.repository.CustomerRepository;
import com.imad.prediction_saas.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubscriptionService {

    private final SubscriptionRepository repo;
    private final CustomerRepository customerRepo;

    public SubscriptionService(SubscriptionRepository repo, CustomerRepository customerRepo) {
        this.repo = repo;
        this.customerRepo = customerRepo;
    }

    // Map entity -> DTO
    public SubscriptionResponse toDto(Subscription sub) {
        SubscriptionResponse dto = new SubscriptionResponse();
        dto.setId(sub.getId());
        dto.setCustomerId(sub.getCustomer().getId());
        dto.setCustomerName(sub.getCustomer().getName());
        dto.setCustomerPlanType(sub.getCustomer().getPlanType());
        dto.setStartDate(sub.getStartDate());
        dto.setEndDate(sub.getEndDate());
        dto.setAmount(sub.getAmount());
        dto.setStatus(sub.getStatus());
        return dto;
    }

    public List<SubscriptionResponse> getAllSubscriptionDtos() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public SubscriptionResponse getSubscriptionDto(Long id) {
        Subscription sub = repo.findById(id)
                               .orElseThrow(() -> new ResourceNotFoundException("Subscription not found"));
        return toDto(sub);
    }

    public SubscriptionResponse createSubscription(SubscriptionRequest request) {
        Customer customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Subscription sub = new Subscription();
        sub.setCustomer(customer);
        sub.setStartDate(request.getStartDate());
        sub.setEndDate(request.getEndDate());
        sub.setAmount(request.getAmount());
        sub.setStatus(request.getStatus());

        return toDto(repo.save(sub));
    }

    public SubscriptionResponse updateSubscription(Long id, SubscriptionRequest request) {
        Subscription existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription not found"));

        Customer customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        existing.setCustomer(customer);
        existing.setStartDate(request.getStartDate());
        existing.setEndDate(request.getEndDate());
        existing.setAmount(request.getAmount());
        existing.setStatus(request.getStatus());

        return toDto(repo.save(existing));
    }

    public void deleteSubscription(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Subscription not found");
        }
        repo.deleteById(id);
    }
}
