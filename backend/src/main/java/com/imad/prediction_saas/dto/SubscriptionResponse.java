package com.imad.prediction_saas.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class SubscriptionResponse {
    private Long id;
    private Long customerId;
    private String customerName;
    private String customerPlanType;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double amount;
    private String status;
}

