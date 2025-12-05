package com.imad.prediction_saas.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name= "metrics")

public class Metrics {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
    private LocalDate month;
    private Integer logins;
    private Integer featureUsage;
    private Integer supportTickets;
    private Boolean churned = false;

}