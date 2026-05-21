package com.legaldoc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.legaldoc.model.DTOs.*;
import com.legaldoc.model.DTOs.Content;
import com.legaldoc.model.DTOs.GeminiRequest;
import com.legaldoc.model.DTOs.GeminiResponse;
import com.legaldoc.model.DTOs.GenerationConfig;
import com.legaldoc.model.DTOs.Part;

@Service
public class AIService {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    public AIService(WebClient.Builder webClientBuilder, ObjectMapper objectMapper) {
        this.webClient = webClientBuilder.build();
        this.objectMapper = objectMapper;
    }

    public Object callGemini(String prompt, String responseMimeType) throws Exception {
        
        // Only attach GenerationConfig if we explicitly need JSON.
        // Google often throws 400 errors if you pass unsupported text/plain mime types.
        GenerationConfig config = null;
        if ("application/json".equals(responseMimeType)) {
            config = new GenerationConfig(responseMimeType, 0.0);
        }

        GeminiRequest request = new GeminiRequest(
                List.of(new Content(List.of(new Part(prompt)))),
                config
        );

        String fullUrl = apiUrl + "?key=" + apiKey;

        try {
            GeminiResponse response = webClient.post()
                    .uri(fullUrl)
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(GeminiResponse.class)
                    .block();

            if (response != null && response.getCandidates() != null && !response.getCandidates().isEmpty()) {
                String textResponse = response.getCandidates().get(0).getContent().getParts().get(0).getText();
                
                if ("application/json".equals(responseMimeType)) {
                    try {
                        return objectMapper.readValue(textResponse, Object.class);
                    } catch (Exception e) {
                        return textResponse;
                    }
                }
                return textResponse;
            }
            throw new RuntimeException("Empty response from AI");

        } catch (WebClientResponseException e) {
            // This extracts the EXACT error body from Google so we aren't guessing!
            String errorBody = e.getResponseBodyAsString();
            throw new RuntimeException("Google API Error: " + errorBody);
        }
    }
}