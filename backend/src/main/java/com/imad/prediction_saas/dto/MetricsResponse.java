package com.imad.prediction_saas.dto;

import com.imad.prediction_saas.entity.Customer;
import com.imad.prediction_saas.entity.Metrics;
import java.time.LocalDate;

public class MetricsResponse {
    private Long id;
    private Customer customer;
    private LocalDate month;
    private Integer logins;
    private Integer featureUsage;
    private Integer supportTickets;
    private boolean churned;

    public MetricsResponse(Metrics metric) {
        this.id = metric.getId();
        this.customer = metric.getCustomer();
        this.month = metric.getMonth();
        this.logins = metric.getLogins();
        this.featureUsage = metric.getFeatureUsage();
        this.supportTickets = metric.getSupportTickets();
        this.churned = metric.getChurned();
    }

}
