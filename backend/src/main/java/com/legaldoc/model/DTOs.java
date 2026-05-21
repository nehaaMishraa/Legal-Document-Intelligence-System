package com.legaldoc.model;

import java.util.List;

public class DTOs {

    public static class UploadResponse {
        private String docId;
        private String message;

        public UploadResponse() {}
        public UploadResponse(String docId, String message) { this.docId = docId; this.message = message; }
        public String getDocId() { return docId; }
        public void setDocId(String docId) { this.docId = docId; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }

    public static class AnalyzeRequest {
        private String docId;
        private String analysisType;
        private String language;

        public AnalyzeRequest() {}
        public AnalyzeRequest(String docId, String analysisType, String language) { this.docId = docId; this.analysisType = analysisType; this.language = language; }
        public String getDocId() { return docId; }
        public void setDocId(String docId) { this.docId = docId; }
        public String getAnalysisType() { return analysisType; }
        public void setAnalysisType(String analysisType) { this.analysisType = analysisType; }
        public String getLanguage() { return language; }
        public void setLanguage(String language) { this.language = language; }
    }

    public static class AnalyzeResponse {
        private String jobId;
        private String status;

        public AnalyzeResponse() {}
        public AnalyzeResponse(String jobId, String status) { this.jobId = jobId; this.status = status; }
        public String getJobId() { return jobId; }
        public void setJobId(String jobId) { this.jobId = jobId; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

    public static class JobStatusResponse {
        private String jobId;
        private String status;
        private Object result;
        private String error;

        public JobStatusResponse() {}
        public JobStatusResponse(String jobId, String status, Object result, String error) { this.jobId = jobId; this.status = status; this.result = result; this.error = error; }
        public String getJobId() { return jobId; }
        public void setJobId(String jobId) { this.jobId = jobId; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public Object getResult() { return result; }
        public void setResult(Object result) { this.result = result; }
        public String getError() { return error; }
        public void setError(String error) { this.error = error; }
    }
    
    public static class GeminiRequest {
        private List<Content> contents;
        private GenerationConfig generationConfig;

        public GeminiRequest() {}
        public GeminiRequest(List<Content> contents, GenerationConfig generationConfig) { this.contents = contents; this.generationConfig = generationConfig; }
        public List<Content> getContents() { return contents; }
        public void setContents(List<Content> contents) { this.contents = contents; }
        public GenerationConfig getGenerationConfig() { return generationConfig; }
        public void setGenerationConfig(GenerationConfig generationConfig) { this.generationConfig = generationConfig; }
    }

    public static class Content {
        private List<Part> parts;

        public Content() {}
        public Content(List<Part> parts) { this.parts = parts; }
        public List<Part> getParts() { return parts; }
        public void setParts(List<Part> parts) { this.parts = parts; }
    }

    public static class Part {
        private String text;

        public Part() {}
        public Part(String text) { this.text = text; }
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
    }

    public static class GenerationConfig {
        private String responseMimeType;
        private double temperature;

        public GenerationConfig() {}
        public GenerationConfig(String responseMimeType, double temperature) { this.responseMimeType = responseMimeType; this.temperature = temperature; }
        public String getResponseMimeType() { return responseMimeType; }
        public void setResponseMimeType(String responseMimeType) { this.responseMimeType = responseMimeType; }
        public double getTemperature() { return temperature; }
        public void setTemperature(double temperature) { this.temperature = temperature; }
    }

    public static class GeminiResponse {
        private List<Candidate> candidates;
        private ErrorDetails error;

        public GeminiResponse() {}
        public GeminiResponse(List<Candidate> candidates, ErrorDetails error) { this.candidates = candidates; this.error = error; }
        public List<Candidate> getCandidates() { return candidates; }
        public void setCandidates(List<Candidate> candidates) { this.candidates = candidates; }
        public ErrorDetails getError() { return error; }
        public void setError(ErrorDetails error) { this.error = error; }
    }

    public static class Candidate {
        private Content content;

        public Candidate() {}
        public Candidate(Content content) { this.content = content; }
        public Content getContent() { return content; }
        public void setContent(Content content) { this.content = content; }
    }
    
    public static class ErrorDetails {
        private String message;

        public ErrorDetails() {}
        public ErrorDetails(String message) { this.message = message; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}