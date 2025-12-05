package com.imad.prediction_saas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeadScoreResponse {

    @JsonProperty("customer_id")
    private Long customerId;

    @JsonProperty("lead_score")
    private Double leadScore;
}

