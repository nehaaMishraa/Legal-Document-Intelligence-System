package com.legaldoc.service;

import com.legaldoc.model.DTOs.JobStatusResponse;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AnalysisService {

    private final AIService aiService;
    private final DocumentService documentService;
    private final LanguageService languageService;

    // IN-MEMORY STORAGE:
    // TODO (Phase 2): Replace this map with Spring Data JPA repository and PostgreSQL
    // Example: analysisResultRepository.save(new AnalysisResultEntity(...));
    private final Map<String, JobStatusResponse> jobStore = new ConcurrentHashMap<>();

    public AnalysisService(AIService aiService, DocumentService documentService, LanguageService languageService) {
        this.aiService = aiService;
        this.documentService = documentService;
        this.languageService = languageService;
    }

    public JobStatusResponse getJobStatus(String jobId) {
        return jobStore.getOrDefault(jobId, new JobStatusResponse(jobId, "NOT_FOUND", null, "Job ID not found."));
    }

    public void initializeJob(String jobId) {
        jobStore.put(jobId, new JobStatusResponse(jobId, "PENDING", null, null));
    }

    @Async("analysisTaskExecutor")
    public void processAnalysisAsync(String jobId, String docId, String analysisType, String langCode) {
        try {
            String documentText = documentService.getDocumentText(docId);
            if (documentText == null) {
                throw new RuntimeException("Document not found for ID: " + docId);
            }

            String lang = languageService.getLanguageName(langCode);
            String prompt = buildPrompt(analysisType, lang, langCode, documentText);
            String mimeType = determineMimeType(analysisType);

            Object result = aiService.callGemini(prompt, mimeType);

            jobStore.put(jobId, new JobStatusResponse(jobId, "COMPLETED", result, null));
            
            // TODO (Phase 2): Save the final result to PostgreSQL database here.

        } catch (Exception e) {
            jobStore.put(jobId, new JobStatusResponse(jobId, "FAILED", null, e.getMessage()));
        }
    }

    private String determineMimeType(String analysisType) {
        return switch (analysisType) {
            case "keyInfo", "rights", "authority" -> "application/json";
            default -> "text/plain"; // detailedSummary, steps
        };
    }

    private String buildPrompt(String type, String langName, String langCode, String docText) {
        return switch (type) {
            case "keyInfo" -> {
                if ("hi".equals(langCode)) {
                    yield "निम्नलिखित कानूनी दस्तावेज़ का विश्लेषण करें। प्रत्येक बिंदु के लिए मुख्य जानकारी निकालें और हिंदी में एक सरल स्पष्टीकरण प्रदान करें।\n" +
                          "आपका आउटपुट एक एकल, वैध JSON ऑब्जेक्ट होना चाहिए जहाँ कुंजी (keys) और मान (values) दोनों हिंदी में हों।\n" +
                          "JSON ऑब्जेक्ट में निम्नलिखित फ़ील्ड के लिए हिंदी में कुंजी होनी चाहिए, यदि वे दस्तावेज़ में मौजूद हैं: \"दस्तावेज़ का प्रकार\", \"शिकायतकर्ता की जानकारी\", \"आरोपी की जानकारी\", \"घटना का सारांश\", \"घटना की तारीख\", \"रिपोर्ट की तारीख\", \"स्थान\", \"कानून की धाराएं\", \"महत्वपूर्ण अवलोकन\"।\n" +
                          "यदि कोई फ़ील्ड मौजूद नहीं है, तो उसे JSON से हटा दें।\n" +
                          "Document: --- " + docText + " ---";
                } else {
                    yield "Analyze the following legal document and extract the key information.\n" +
                          "Your output MUST be a single, valid JSON object where the keys are in camelCase (e.g., \"documentType\") and the values are simple strings or an array of strings.\n" +
                          "The JSON object should have keys for the following fields, if they are present in the document: \"documentType\", \"complainantInfo\", \"accusedInfo\", \"incidentSummary\", \"incidentDate\", \"reportDate\", \"location\", \"sectionsOfLaw\", \"criticalObservation\".\n" +
                          "For \"complainantInfo\" and \"accusedInfo\", combine all details into a single descriptive string.\n" +
                          "For \"sectionsOfLaw\", return an array of strings.\n" +
                          "If a field is not present, omit the key from the JSON.\n" +
                          "Document: --- " + docText + " ---";
                }
            }
            case "detailedSummary" -> 
                "You are an expert legal assistant. Provide a detailed, comprehensive summary of the following document in " + langName + ".\n" +
                "The summary should be well-structured with clear headings for different sections.\n" +
                "Under each heading, present the specific details as a bulleted list.\n" +
                "Make it easy for a non-lawyer to read and understand.\n" +
                "Format the entire output using Markdown.\n" +
                "Document: --- " + docText + " ---";
                
            case "rights" -> 
                "Based on the following document, list the user's rights and their obligations/responsibilities. Provide the output in " + langName + ". Format the output as a JSON object with two keys (in English): \"rights\" and \"obligations\". Each key should have an array of strings as its value. If there are no rights or obligations, provide an empty array. Document: --- " + docText + " ---";
                
            case "steps" -> 
                "Based on the following document, provide a numbered list of actionable next steps for a common person with no legal knowledge. Provide the output in " + langName + ". Format the output as a Markdown numbered list. Document: --- " + docText + " ---";
                
            case "authority" -> 
                "Based on the location and context of the following document, identify the relevant local authority a person might need to contact. Provide their name, address, and website if possible. Provide the output in " + langName + ". Format as a JSON object with keys (in English) \"name\", \"address\", \"website\". If not applicable, return a JSON object with a single key \"name\" and value \"Not applicable for this document type.\". Document: --- " + docText + " ---";
                
            default -> throw new IllegalArgumentException("Unknown analysis type: " + type);
        };
    }
}