package com.imad.prediction_saas.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.AssertTrue;
import java.time.LocalDate;

@Data
public class SubscriptionRequest {
    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private Double amount;

    @NotNull(message = "Status is required")
    private String status;
    
    @AssertTrue(message = "End date must be after start date")
    public boolean isEndDateValid() {
        return startDate != null && endDate != null && !endDate.isBefore(startDate);
    }

}
