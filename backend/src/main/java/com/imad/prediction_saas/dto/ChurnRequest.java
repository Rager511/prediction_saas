package com.imad.prediction_saas.dto;

import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ChurnRequest {

    @NotNull(message = "Customer ID is required")
    @JsonProperty("customer_id")
    private Long customerId;

    @NotNull(message = "Tenure is required")
    private Double tenure;

    @NotNull(message = "Monthly charges are required")
    @JsonProperty("monthly_charges")
    private Double monthlyCharges;

    @NotNull(message = "Total charges are required")
    @JsonProperty("total_charges")
    private Double totalCharges;
}
