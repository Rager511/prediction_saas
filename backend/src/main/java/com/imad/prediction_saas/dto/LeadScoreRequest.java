package com.imad.prediction_saas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class LeadScoreRequest {
    @NotNull(message = "Customer ID is required")
    @JsonProperty("customer_id")
    private Long customerId;

    @NotNull(message = "Value is required")
    @Min(value = 0, message = "Value must be >= 0")
    private Double value;

    @JsonProperty("last_interaction_days")
    private Integer lastInteractionDays;
}
