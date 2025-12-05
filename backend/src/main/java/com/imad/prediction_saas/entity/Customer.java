package com.imad.prediction_saas.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;      
    private Double mrr;  
    private String planType;
    private LocalDate signupDate;
    private LocalDate lastActiveDate;
    

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
