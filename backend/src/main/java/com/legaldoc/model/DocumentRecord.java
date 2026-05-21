package com.legaldoc.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "documents")
public class DocumentRecord {

    @Id
    private String id; // This will match the docId you already generate

    private String originalFileName;
    
    // We use TEXT instead of VARCHAR because legal docs are long!
    @Column(columnDefinition="TEXT")
    private String extractedText;

    @Column(columnDefinition="TEXT")
    private String summaryResult;

    @Column(columnDefinition="TEXT")
    private String rightsResult;

    @Column(columnDefinition="TEXT")
    private String stepsResult;

    @Column(columnDefinition="TEXT")
    private String authorityResult;

    private LocalDateTime uploadedAt;

    public DocumentRecord() {
        this.uploadedAt = LocalDateTime.now();
    }

    // --- Standard Getters and Setters ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getOriginalFileName() { return originalFileName; }
    public void setOriginalFileName(String originalFileName) { this.originalFileName = originalFileName; }
    public String getExtractedText() { return extractedText; }
    public void setExtractedText(String extractedText) { this.extractedText = extractedText; }
    public String getSummaryResult() { return summaryResult; }
    public void setSummaryResult(String summaryResult) { this.summaryResult = summaryResult; }
    public String getRightsResult() { return rightsResult; }
    public void setRightsResult(String rightsResult) { this.rightsResult = rightsResult; }
    public String getStepsResult() { return stepsResult; }
    public void setStepsResult(String stepsResult) { this.stepsResult = stepsResult; }
    public String getAuthorityResult() { return authorityResult; }
    public void setAuthorityResult(String authorityResult) { this.authorityResult = authorityResult; }
    public LocalDateTime getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }
}