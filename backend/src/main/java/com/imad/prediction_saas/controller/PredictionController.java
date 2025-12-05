package com.imad.prediction_saas.controller;

import com.imad.prediction_saas.dto.PredictionRequest;
import com.imad.prediction_saas.dto.PredictionResponse;
import com.imad.prediction_saas.service.PredictionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/predictions")
public class PredictionController {

    private final PredictionService service;

    public PredictionController(PredictionService service) {
        this.service = service;
    }

    @GetMapping
    public List<PredictionResponse> getAllPredictions() {
        return service.getAllPredictionsDtos();
    }

    @GetMapping("/customer/{customerId}")
    public List<PredictionResponse> getByCustomer(@PathVariable Long customerId) {
        return service.getPredictionsByCustomerDtos(customerId);
    }

    // Lead prediction
    @PostMapping("/lead")
    public PredictionResponse createLeadPrediction(@Valid @RequestBody PredictionRequest request) {
        return service.createLeadPrediction(request);
    }

    // Churn prediction
    @PostMapping("/churn")
    public PredictionResponse createChurnPrediction(@Valid @RequestBody PredictionRequest request) {
        return service.createChurnPrediction(request);
    }

    // Revenue prediction
    @PostMapping("/revenue")
    public PredictionResponse createRevenuePrediction(@Valid @RequestBody PredictionRequest request) {
        return service.createRevenuePrediction(request);
    }

    @DeleteMapping("/{id}")
    public void deletePrediction(@PathVariable Long id) {
        service.deletePrediction(id);
    }
}
