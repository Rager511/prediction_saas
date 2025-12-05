package com.imad.prediction_saas.controller;

import com.imad.prediction_saas.entity.Metrics;
import com.imad.prediction_saas.service.MetricsService;
import com.imad.prediction_saas.dto.MetricsRequest;
import com.imad.prediction_saas.dto.MetricsResponse;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;


import java.util.List;

@RestController
@RequestMapping("/api/metrics")
public class MetricsController {
    private final MetricsService service;

    public MetricsController(MetricsService service) {
        this.service = service;
    }

    @GetMapping
    public List<Metrics> getAllMetrics() {
        return service.getAllMetrics();
    }

    @GetMapping("/{id}")
    public Metrics getById(@PathVariable Long id){
        return service.getMetrics(id);
    }

    @PostMapping
    public MetricsResponse createMetric(@Valid @RequestBody MetricsRequest request){
        return service.createMetric(request);
    }

    @PutMapping("/{id}")
    public MetricsResponse updateMetric(@PathVariable Long id, @RequestBody MetricsRequest request) {
        return service.updateMetric(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteMetric(id);
    }


}
