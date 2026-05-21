# AI Legal Document Analyzer

An AI-powered multilingual legal document analysis platform built using Spring Boot, PostgreSQL and Google Gemini API.

The system processes PDF/TXT legal documents asynchronously and generates structured legal summaries, procedural guidance and contextual legal analysis workflows.

---

## Features

- Multilingual legal document simplification (English/Hindi)
- PDF and TXT document ingestion
- AI-powered legal summarization
- Rights and obligations extraction
- Procedural guidance generation
- Authority recommendation workflows
- Asynchronous backend processing
- REST API architecture
- PostgreSQL persistence layer
- Concurrent AI analysis task execution

---

## Tech Stack

### Backend
- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- REST APIs
- Async Task Execution

### Frontend
- HTML
- CSS
- JavaScript

### AI & NLP
- Google Gemini API
- NLP-based document analysis

---

## System Architecture

```text
Document Upload
      ↓
Spring Boot REST API
      ↓
Async Processing Layer
      ↓
Gemini AI Analysis
      ↓
Structured JSON Extraction
      ↓
PostgreSQL Storage
      ↓
Frontend Rendering
```

---

## Project Structure

```text
backend/
├── src/main/java/com/legaldoc
│   ├── controller
│   ├── service
│   ├── repository
│   ├── model
│   └── config
│
├── src/main/resources
│   ├── application.properties
│   └── schema.sql
│
└── pom.xml

frontend/
├── index.html
├── style.css
└── script.js
```

---



