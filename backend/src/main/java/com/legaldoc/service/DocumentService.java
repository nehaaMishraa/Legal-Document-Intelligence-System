package com.legaldoc.service;

import java.util.UUID;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.legaldoc.model.DocumentRecord;
import com.legaldoc.repository.DocumentRepository;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;

    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public DocumentRecord processAndSaveFile(MultipartFile file) throws Exception {
        String extractedText = "";
        
        if (file.getOriginalFilename() != null && file.getOriginalFilename().toLowerCase().endsWith(".pdf")) {
            try (PDDocument document = PDDocument.load(file.getInputStream())) {
                PDFTextStripper stripper = new PDFTextStripper();
                extractedText = stripper.getText(document);
            }
        } else {
            extractedText = new String(file.getBytes());
        }

        DocumentRecord record = new DocumentRecord();
        record.setId(UUID.randomUUID().toString());
        record.setOriginalFileName(file.getOriginalFilename());
        record.setExtractedText(extractedText);

        return documentRepository.save(record);
    }
    
    public DocumentRecord getDocument(String id) {
        return documentRepository.findById(id).orElse(null);
    }

    // --- The missing method AnalysisService is looking for ---
    public String getDocumentText(String id) {
        DocumentRecord record = getDocument(id);
        return record != null ? record.getExtractedText() : null;
    }
}