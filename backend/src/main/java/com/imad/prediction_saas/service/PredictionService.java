package com.imad.prediction_saas.service;

import com.imad.prediction_saas.dto.*;
import com.imad.prediction_saas.entity.Customer;
import com.imad.prediction_saas.entity.Prediction;
import com.imad.prediction_saas.exception.ResourceNotFoundException;
import com.imad.prediction_saas.repository.CustomerRepository;
import com.imad.prediction_saas.repository.PredictionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PredictionService {

    private final PredictionRepository repo;
    private final CustomerRepository customerRepository;
    private final AiService aiService;

    public PredictionService(PredictionRepository repo, CustomerRepository customerRepository, AiService aiService) {
        this.repo = repo;
        this.customerRepository = customerRepository;
        this.aiService = aiService;
    }

    private PredictionResponse mapToDto(Prediction prediction) {
        return new PredictionResponse(prediction);
    }

    /** Lead prediction (uses LeadScoreRequest/Response) */
    public PredictionResponse createLeadPrediction(PredictionRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Prediction prediction = new Prediction();
        prediction.setCustomer(customer);
        prediction.setValue(request.getValue());
        prediction.setPredictionDate(LocalDateTime.now());

        LeadScoreRequest leadReq = new LeadScoreRequest();
        leadReq.setCustomerId(request.getCustomerId());
        leadReq.setValue(request.getValue());
        leadReq.setLastInteractionDays(request.getLastInteractionDays() != null ? request.getLastInteractionDays() : 0);

        LeadScoreResponse leadResp = aiService.getLeadScore(leadReq);

        prediction.setChurnProbability(0.0); // not relevant for lead
        prediction.setPredictedMrr(leadResp != null && leadResp.getLeadScore() != null ? leadResp.getLeadScore() : 0.0);

        Prediction saved = repo.save(prediction);
        return mapToDto(saved);
    }

    /** Churn prediction (uses ChurnRequest/Response) */
    public PredictionResponse createChurnPrediction(PredictionRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Prediction prediction = new Prediction();
        prediction.setCustomer(customer);
        prediction.setValue(request.getValue());
        prediction.setPredictionDate(LocalDateTime.now());

        ChurnRequest churnReq = new ChurnRequest();
        churnReq.setCustomerId(request.getCustomerId());
        churnReq.setTenure(customer.getSignupDate() != null
                ? (double) java.time.temporal.ChronoUnit.MONTHS.between(customer.getSignupDate(), java.time.LocalDate.now())
                : 0.0);
        churnReq.setMonthlyCharges(customer.getMrr() != null ? customer.getMrr() : 0.0);
        churnReq.setTotalCharges(customer.getMrr() != null && customer.getSignupDate() != null
                ? customer.getMrr() * (double) java.time.temporal.ChronoUnit.MONTHS.between(customer.getSignupDate(), java.time.LocalDate.now())
                : 0.0);

        ChurnResponse churnResp = aiService.predictChurn(churnReq);

        prediction.setChurnProbability(churnResp != null ? churnResp.getChurnProbability() : 0.0);
        prediction.setPredictedMrr(0.0); // not relevant

        Prediction saved = repo.save(prediction);
        return mapToDto(saved);
    }

    /** Revenue prediction (uses RevenueRequest/Response) */
    public PredictionResponse createRevenuePrediction(PredictionRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        Prediction prediction = new Prediction();
        prediction.setCustomer(customer);
        prediction.setValue(request.getValue());
        prediction.setPredictionDate(LocalDateTime.now());

        RevenueRequest revReq = new RevenueRequest();
        revReq.setCustomerId(request.getCustomerId());
        revReq.setCurrentMrr(request.getValue());
        revReq.setMonthsActive(customer.getSignupDate() != null
                ? (int) java.time.temporal.ChronoUnit.MONTHS.between(customer.getSignupDate(), LocalDate.now())
                : 0);
        revReq.setGrowthFactor(1.0);

        RevenueResponse revResp = aiService.predictRevenue(revReq);

        prediction.setChurnProbability(0.0); // not relevant
        prediction.setPredictedMrr(revResp != null ? revResp.getPredictedMrr() : 0.0);

        Prediction saved = repo.save(prediction);
        return mapToDto(saved);
    }

    // --- GET/DELETE methods remain unchanged ---

    public List<PredictionResponse> getAllPredictionsDtos() {
        return repo.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public List<PredictionResponse> getPredictionsByCustomerDtos(Long customerId) {
        return repo.findByCustomerIdOrderByPredictionDateDesc(customerId).stream()
                .map(this::mapToDto).collect(Collectors.toList());
    }

    public void deletePrediction(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Prediction not found");
        repo.deleteById(id);
    }
}
