package com.imad.prediction_saas.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
public class RevenueResponse {
    private final Long customerId;
    private final Double predictedMrr;

    public RevenueResponse() {
        this.customerId = null;
        this.predictedMrr = 0.0;
    }

    @Builder
    public RevenueResponse(Long customerId, Double predictedMrr) {
        this.customerId = customerId;
        this.predictedMrr = predictedMrr != null ? predictedMrr : 0.0;
    }
}