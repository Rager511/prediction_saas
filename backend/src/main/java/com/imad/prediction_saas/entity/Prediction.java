package com.imad.prediction_saas.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "predictions")
public class Prediction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    private Double value;

    private Double churnProbability;
    private Double predictedMrr;
    private LocalDateTime predictionDate = LocalDateTime.now();
}