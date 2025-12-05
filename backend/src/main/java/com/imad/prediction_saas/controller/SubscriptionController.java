package com.imad.prediction_saas.controller;

import com.imad.prediction_saas.dto.SubscriptionRequest;
import com.imad.prediction_saas.dto.SubscriptionResponse;
import com.imad.prediction_saas.service.SubscriptionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionService service;

    public SubscriptionController(SubscriptionService service) {
        this.service = service;
    }

    @GetMapping
    public List<SubscriptionResponse> getAllSubscriptions() {
        return service.getAllSubscriptionDtos();
    }

    @GetMapping("/{id}")
    public SubscriptionResponse getById(@PathVariable Long id) {
        return service.getSubscriptionDto(id);
    }

    @PostMapping
    public SubscriptionResponse createSubscription(@RequestBody SubscriptionRequest request) {
        return service.createSubscription(request);
    }

    @PutMapping("/{id}")
    public SubscriptionResponse updateSubscription(@PathVariable Long id,
                                                   @RequestBody SubscriptionRequest request) {
        return service.updateSubscription(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteSubscription(id);
    }
}
