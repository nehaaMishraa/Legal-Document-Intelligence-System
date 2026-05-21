package com.legaldoc.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.legaldoc.model.DocumentRecord;
import com.legaldoc.service.DocumentService;

@RestController
@RequestMapping("/api")
// REMOVED the conflicting @CrossOrigin annotation!
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadDocument(@RequestParam("file") MultipartFile file) {
        try {
            DocumentRecord savedRecord = documentService.processAndSaveFile(file);
            
            Map<String, String> response = new HashMap<>();
            response.put("docId", savedRecord.getId());
            response.put("extractedText", savedRecord.getExtractedText());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }
}