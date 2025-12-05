package com.imad.prediction_saas.dto;

import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
public class CustomerRequest {
    @NotBlank(message = "Customer name is required")
    private String name;

    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Plan type is required")
    private String planType;

    @NotNull(message = "Monthly recurring revenue (MRR) is required")
    private Double mrr;
}
