package com.imad.prediction_saas.service;

import com.imad.prediction_saas.dto.*;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class AiService {

    private static final String CIRCUIT_NAME = "aiService";
    private final RestTemplate restTemplate;
    private final MeterRegistry meterRegistry;
    private final String baseUrl = "http://localhost:8000/predict";

    public AiService(RestTemplateBuilder builder, MeterRegistry meterRegistry) {
        // Configure RestTemplate to serialize Java objects as snake_case
        ObjectMapper mapper = new ObjectMapper();
        mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);

        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
        converter.setObjectMapper(mapper);

        this.restTemplate = builder
                .messageConverters(converter)
                .setConnectTimeout(Duration.ofSeconds(3))
                .setReadTimeout(Duration.ofSeconds(3))
                .build();

        this.meterRegistry = meterRegistry;
    }

    @Cacheable(value = "leadScores", key = "#request.hashCode()")
    @CircuitBreaker(name = CIRCUIT_NAME, fallbackMethod = "fallbackLeadScore")
    @Retry(name = CIRCUIT_NAME)
    public LeadScoreResponse getLeadScore(LeadScoreRequest request) {
        LeadScoreResponse response = sendRequest(baseUrl + "/lead_score", request, LeadScoreResponse.class);
        if (response == null) return fallbackLeadScore(request, new RuntimeException("AI returned null"));
        return response;
    }

    @Cacheable(value = "churnPredictions", key = "#request.hashCode()")
    @CircuitBreaker(name = CIRCUIT_NAME, fallbackMethod = "fallbackChurn")
    @Retry(name = CIRCUIT_NAME)
    public ChurnResponse predictChurn(ChurnRequest request) {
        ChurnResponse response = sendRequest(baseUrl + "/churn", request, ChurnResponse.class);
        if (response == null) {
            log.warn("AI service returned null for churn prediction for customer {}", request.getCustomerId());
            return new ChurnResponse(null, 0.0);        
        }
        return response;
    }

    @Cacheable(value = "revenueForecasts", key = "#request.hashCode()")
    @CircuitBreaker(name = CIRCUIT_NAME, fallbackMethod = "fallbackRevenue")
    @Retry(name = CIRCUIT_NAME)
    public RevenueResponse predictRevenue(RevenueRequest request) {
        RevenueResponse response = sendRequest(baseUrl + "/revenue", request, RevenueResponse.class);
        if (response == null) {
            log.warn("AI service returned null for revenue prediction for customer {}", request.getCustomerId());
            return new RevenueResponse();
        }
        return response; 
    }

    private <T, R> R sendRequest(String url, T request, Class<R> responseType) {
        long start = System.currentTimeMillis();
        try {
            log.info("Sending request to AI Service: {}", url);
            ResponseEntity<R> response = restTemplate.postForEntity(url, request, responseType);
            long duration = System.currentTimeMillis() - start;

            meterRegistry.timer("ai.requests.duration").record(duration, TimeUnit.MILLISECONDS);
            meterRegistry.counter("ai.requests.success").increment();

            log.info("AI Service responded in {} ms: {}", duration, response.getBody());
            return response.getBody();

        } catch (RestClientException e) {
            meterRegistry.counter("ai.requests.failed").increment();
            log.error("AI request to {} failed: {}", url, e.getMessage());
            return null;
        }
    }

    private LeadScoreResponse fallbackLeadScore(LeadScoreRequest request, Throwable t) {
        log.warn("Fallback triggered for Lead Score: {}", t.getMessage());
        meterRegistry.counter("ai.requests.fallback").increment();
        return new LeadScoreResponse(0L, 0.0);
    }

    private ChurnResponse fallbackChurn(ChurnRequest request, Throwable t) {
        log.warn("Fallback triggered for Churn: {}", t.getMessage());
        meterRegistry.counter("ai.requests.fallback").increment();
        return new ChurnResponse(null, 0.0);    
    }

    private RevenueResponse fallbackRevenue(RevenueRequest request, Throwable t) {
        log.warn("Fallback triggered for Revenue: {}", t.getMessage());
        meterRegistry.counter("ai.requests.fallback").increment();
        return new RevenueResponse();
    }
}
