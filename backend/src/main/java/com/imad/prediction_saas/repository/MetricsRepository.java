package com.imad.prediction_saas.repository;

import com.imad.prediction_saas.entity.Metrics;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface MetricsRepository extends JpaRepository<Metrics, Long> {
    List<Metrics> findByCustomerId(Long customerId);
}
