package com.Yujinne.docflow.dto;

import com.Yujinne.docflow.domain.Document;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class DocumentResponse {

    private Long id;
    private String originalFilename;
    private String storedFilename;
    private String storedPath;
    private String contentType;
    private Long size;
    private String extractedText;
    private LocalDateTime createdAt;

    public static DocumentResponse from(Document document) {
        return DocumentResponse.builder()
                .id(document.getId())
                .originalFilename(document.getOriginalFilename())
                .storedFilename(document.getStoredFilename())
                .storedPath(document.getStoredPath())
                .contentType(document.getContentType())
                .size(document.getSize())
                .extractedText(document.getExtractedText())
                .createdAt(document.getCreatedAt())
                .build();
    }
}