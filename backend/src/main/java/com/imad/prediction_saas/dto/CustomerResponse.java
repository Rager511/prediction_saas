package com.imad.prediction_saas.dto;

import lombok.Data;

@Data
public class CustomerResponse {
    private Long id;
    private String name;
    private String email;
    private String planType;
    private Double mrr;
}
