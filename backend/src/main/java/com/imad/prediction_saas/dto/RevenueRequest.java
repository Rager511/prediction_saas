package com.imad.prediction_saas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class RevenueRequest {
    @NotNull(message = "Customer ID is required")
    @JsonProperty("customer_id")
    private Long customerId;

    @NotNull(message = "Current MRR is required")
    @Min(value = 0, message = "MRR must be >= 0")
    @JsonProperty("current_mrr")
    private Double currentMrr;

    @NotNull(message = "Months active is required")
    @Min(value = 0, message = "Months active must be >= 0")
    @JsonProperty("months_active")
    private Integer monthsActive;

    @JsonProperty("growth_factor")
    private Double growthFactor; // optional, default 1.0
}