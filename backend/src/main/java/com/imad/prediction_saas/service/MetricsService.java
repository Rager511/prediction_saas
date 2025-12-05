package com.imad.prediction_saas.service;

import com.imad.prediction_saas.entity.Customer;
import com.imad.prediction_saas.entity.Metrics;
import com.imad.prediction_saas.dto.MetricsRequest;
import com.imad.prediction_saas.dto.MetricsResponse;
import com.imad.prediction_saas.repository.CustomerRepository;
import com.imad.prediction_saas.repository.MetricsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MetricsService {
    private final MetricsRepository metricsRepo;
    private final CustomerRepository customerRepo;

    public MetricsService(MetricsRepository metricsRepo, CustomerRepository customerRepo) {
        this.metricsRepo = metricsRepo;
        this.customerRepo = customerRepo;
    }

    public List<Metrics> getAllMetrics() {
        return metricsRepo.findAll();
    }

    public Metrics getMetrics(Long id) {
        return metricsRepo.findById(id).orElse(null);
    }

    public MetricsResponse createMetric(MetricsRequest request) {
        Customer customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Metrics metric = new Metrics();
        metric.setCustomer(customer);
        metric.setMonth(request.getMonth());
        metric.setLogins(request.getLogins());
        metric.setFeatureUsage(request.getFeatureUsage());
        metric.setSupportTickets(request.getSupportTickets());
        metric.setChurned(request.isChurned());

        Metrics saved = metricsRepo.save(metric);
        return new MetricsResponse(saved);
    }

    public MetricsResponse updateMetric(Long id, MetricsRequest request) {
        Metrics existing = metricsRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Metrics not found"));

        Customer customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        existing.setCustomer(customer);
        existing.setMonth(request.getMonth());
        existing.setLogins(request.getLogins());
        existing.setFeatureUsage(request.getFeatureUsage());
        existing.setSupportTickets(request.getSupportTickets());
        existing.setChurned(request.isChurned());

        Metrics saved = metricsRepo.save(existing);
        return new MetricsResponse(saved);
    }

    public void deleteMetric(Long id) {
        metricsRepo.deleteById(id);
    }
}
