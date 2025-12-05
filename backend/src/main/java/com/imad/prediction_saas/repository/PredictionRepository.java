package com.imad.prediction_saas.repository;

import com.imad.prediction_saas.entity.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PredictionRepository extends JpaRepository<Prediction, Long> {

    List<Prediction> findByCustomerIdOrderByPredictionDateDesc(Long customerId);

    List<Prediction> findTop100ByChurnProbabilityIsNull();
}
