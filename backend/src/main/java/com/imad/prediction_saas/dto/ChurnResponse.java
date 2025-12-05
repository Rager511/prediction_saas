package com.imad.prediction_saas.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class ChurnResponse {

    @JsonProperty("customer_id")
    private final Long customerId;

    @JsonProperty("churn_probability")
    private final Double churnProbability;

    @JsonCreator
    public ChurnResponse(
        @JsonProperty("customer_id") Long customerId,
        @JsonProperty("churn_probability") Double churnProbability
    ) {
        this.customerId = customerId;
        this.churnProbability = churnProbability != null ? churnProbability : 0.0;
    }
}
