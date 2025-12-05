package com.imad.prediction_saas.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MetricsRequest {
    @NotNull
    private Long customerId;

    @NotNull
    private LocalDate month;

    private Integer logins;
    private Integer featureUsage;
    private Integer supportTickets;
    private boolean churned;
}
