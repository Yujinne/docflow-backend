package com.Yujinne.docflow.repository;

import com.Yujinne.docflow.domain.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository
        extends JpaRepository<Document, Long> {

}