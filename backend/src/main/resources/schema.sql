-- =========================================================================
-- PostgreSQL Schema for Phase 2 Implementation (Spring Data JPA)
-- =========================================================================

CREATE TABLE IF NOT EXISTS documents (
    id VARCHAR(255) PRIMARY KEY,
    filename VARCHAR(255) NOT NULL,
    extracted_text TEXT NOT NULL,
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS analysis_results (
    id VARCHAR(255) PRIMARY KEY,
    doc_id VARCHAR(255) REFERENCES documents(id) ON DELETE CASCADE,
    analysis_type VARCHAR(50) NOT NULL,
    language VARCHAR(10) NOT NULL,
    result TEXT NOT NULL, -- Stores JSON string or Markdown text
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for faster lookups
CREATE INDEX idx_analysis_doc_id ON analysis_results(doc_id);