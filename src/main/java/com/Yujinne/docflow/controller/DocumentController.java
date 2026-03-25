package com.Yujinne.docflow.controller;

import com.Yujinne.docflow.dto.DocumentCreateRequest;
import com.Yujinne.docflow.dto.DocumentResponse;
import com.Yujinne.docflow.service.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @GetMapping
    public ResponseEntity<List<DocumentResponse>> getAllDocuments() {
        return ResponseEntity.ok(documentService.getAllDocuments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentResponse> getDocument(@PathVariable Long id) {
        return ResponseEntity.ok(documentService.getDocument(id));
    }

    @PostMapping
    public ResponseEntity<DocumentResponse> createDocument(
            @RequestBody DocumentCreateRequest request) {

        return ResponseEntity.ok(documentService.createDocument(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDocument(@PathVariable Long id){
        documentService.deleteDocument(id);
        return ResponseEntity.ok("문서 삭제 완료");
    }
}