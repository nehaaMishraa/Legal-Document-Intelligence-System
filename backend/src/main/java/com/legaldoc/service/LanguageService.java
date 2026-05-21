package com.legaldoc.service;

import org.springframework.stereotype.Service;

@Service
public class LanguageService {
    
    public String getLanguageName(String langCode) {
        if ("hi".equalsIgnoreCase(langCode)) {
            return "Hindi";
        }
        return "Simple English";
    }
}