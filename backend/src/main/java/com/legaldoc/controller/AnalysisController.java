package com.legaldoc.controller;

import com.legaldoc.model.DTOs.AnalyzeRequest;
import com.legaldoc.model.DTOs.AnalyzeResponse;
import com.legaldoc.model.DTOs.JobStatusResponse;
import com.legaldoc.service.AnalysisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class AnalysisController {

    private final AnalysisService analysisService;

    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<AnalyzeResponse> startAnalysis(@RequestBody AnalyzeRequest request) {
        if (request.getDocId() == null || request.getAnalysisType() == null) {
            return ResponseEntity.badRequest().build();
        }

        String jobId = UUID.randomUUID().toString();
        
        // Register job as pending
        analysisService.initializeJob(jobId);
        
        // Trigger async execution
        analysisService.processAnalysisAsync(jobId, request.getDocId(), request.getAnalysisType(), request.getLanguage());

        return ResponseEntity.accepted().body(new AnalyzeResponse(jobId, "PENDING"));
    }

    @GetMapping("/status/{jobId}")
    public ResponseEntity<JobStatusResponse> getJobStatus(@PathVariable String jobId) {
        JobStatusResponse status = analysisService.getJobStatus(jobId);
        if ("NOT_FOUND".equals(status.getStatus())) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(status);
    }
}