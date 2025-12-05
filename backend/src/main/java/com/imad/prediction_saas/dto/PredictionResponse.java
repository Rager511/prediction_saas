package com.imad.prediction_saas.dto;

import com.imad.prediction_saas.entity.Prediction;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

import java.time.LocalDateTime;

@Getter
public class PredictionResponse {
    public enum Status { SUCCESS, FALLBACK }

    private final Long predictionId;
    private final Long customerId;
    private final double churnProbability;
    private final double expectedRevenueChange;
    private final LocalDateTime generatedAt;
    private final Status status;

    public PredictionResponse() {
        this.predictionId = null;
        this.customerId = null;
        this.churnProbability = 0.0;
        this.expectedRevenueChange = 0.0;
        this.generatedAt = LocalDateTime.now();
        this.status = Status.FALLBACK;
    }

    public PredictionResponse(@NonNull Prediction prediction) {
        this.predictionId = prediction.getId();
        this.customerId = prediction.getCustomer() != null ? prediction.getCustomer().getId() : null;
        this.churnProbability = prediction.getChurnProbability() != null ? prediction.getChurnProbability() : 0.0;
        this.expectedRevenueChange = prediction.getPredictedMrr() != null ? prediction.getPredictedMrr() : 0.0;
        this.generatedAt = prediction.getPredictionDate() != null ? prediction.getPredictionDate() : LocalDateTime.now();
        this.status = Status.SUCCESS;
    }

    @Builder
    public PredictionResponse(Long predictionId, Long customerId, double churnProbability,
                              double expectedRevenueChange, LocalDateTime generatedAt, Status status) {
        this.predictionId = predictionId;
        this.customerId = customerId;
        this.churnProbability = churnProbability;
        this.expectedRevenueChange = expectedRevenueChange;
        this.generatedAt = generatedAt != null ? generatedAt : LocalDateTime.now();
        this.status = status != null ? status : Status.FALLBACK;
    }
}