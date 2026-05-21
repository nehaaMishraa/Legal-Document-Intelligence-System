package com.legaldoc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.legaldoc.model.DocumentRecord;

@Repository
public interface DocumentRepository extends JpaRepository<DocumentRecord, String> {
    // JpaRepository automatically provides all the database methods we need!
}