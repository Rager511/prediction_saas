package com.imad.prediction_saas.controller;

import com.imad.prediction_saas.service.AiService;
import com.imad.prediction_saas.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiServiceController {

    private final AiService aiService;

    public AiServiceController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/lead_score")
    public ResponseEntity<LeadScoreResponse> leadScore(@RequestBody LeadScoreRequest request) {
        return ResponseEntity.ok(aiService.getLeadScore(request));
    }

    @PostMapping("/churn")
    public ResponseEntity<ChurnResponse> churn(@Valid @RequestBody ChurnRequest request) {
        return ResponseEntity.ok(aiService.predictChurn(request)); 
    }

    @PostMapping("/revenue")
    public ResponseEntity<RevenueResponse> revenue(@Valid @RequestBody RevenueRequest request) {
        return ResponseEntity.ok(aiService.predictRevenue(request));
    }

    @GetMapping("/status")
    public ResponseEntity<String> checkAiHealth() {
        try {
            LeadScoreRequest dummyReq = new LeadScoreRequest();
            dummyReq.setCustomerId(0L);
            dummyReq.setValue(0.0);
            dummyReq.setLastInteractionDays(0);

            LeadScoreResponse dummyResp = aiService.getLeadScore(dummyReq);

            return ResponseEntity.ok("AI service reachable | last response: " + dummyResp);
        } catch (Exception e) {
            return ResponseEntity.status(503).body("AI service unreachable | error: " + e.getMessage());
        }
    }
}
