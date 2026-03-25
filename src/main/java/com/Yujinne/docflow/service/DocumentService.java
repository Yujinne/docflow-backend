package com.Yujinne.docflow.service;

import com.Yujinne.docflow.domain.Document;
import com.Yujinne.docflow.dto.DocumentCreateRequest;
import com.Yujinne.docflow.dto.DocumentResponse;
import com.Yujinne.docflow.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentService {

    // Dependency Injection
    private final DocumentRepository documentRepository;

    public List<DocumentResponse> getAllDocuments(){
        return documentRepository.findAll()
                .stream()
                .map(DocumentResponse::from)
                .toList();
    }

    // 단건 조회 API
    public DocumentResponse getDocument(Long id) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 문서가 없습니다. id=" + id));

        return DocumentResponse.from(document);
    }

    // POST API
    public DocumentResponse createDocument(DocumentCreateRequest request){

        Document document = Document.builder()
                .originalFilename(request.getOriginalFilename())
                .storedFilename(request.getStoredFilename())
                .storedPath(request.getStoredPath())
                .contentType(request.getContentType())
                .size(request.getSize())
                .extractedText(request.getExtractedText())
                .createdAt(LocalDateTime.now())
                .build();

        Document saved = documentRepository.save(document);

        return DocumentResponse.from(saved);
    }

    // DELETE API
    public void deleteDocument(Long id){
        if (!documentRepository.existsById(id)){
            throw new IllegalArgumentException("해당 문서가 없습니다. id를 확인해주세요.");
        }
        documentRepository.deleteById(id);
    }

}