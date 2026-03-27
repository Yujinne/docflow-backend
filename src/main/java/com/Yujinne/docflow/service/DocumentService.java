package com.Yujinne.docflow.service;

import com.Yujinne.docflow.domain.Document;
import com.Yujinne.docflow.dto.DocumentCreateRequest;
import com.Yujinne.docflow.dto.DocumentResponse;
import com.Yujinne.docflow.repository.DocumentRepository;
import org.springframework.core.io.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentService {

    // Dependency Injection
    private final DocumentRepository documentRepository;

    private final String uploadDir = System.getProperty("user.dir") + "/uploads";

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
        String storedFilename = createStoredFilename(request.getOriginalFilename());

        Document document = Document.builder()
                .originalFilename(request.getOriginalFilename())
                .storedFilename(storedFilename)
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

    // storedFilename 자동 생성
    private String createStoredFilename(String originalFilename){
        String uuid = UUID.randomUUID().toString();

        if(originalFilename == null || !originalFilename.contains(".")){
            return uuid;
        }

        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        return uuid + extension;
    }

    public DocumentResponse uploadDocument(MultipartFile file) {
        // 업로드 파일 비어있는지 검사
        if (file.isEmpty()) {
            throw new IllegalArgumentException("업로드할 파일이 없습니다.");
        }

        try {
            File directory = new File(uploadDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String originalFilename = file.getOriginalFilename();
            String uuid = UUID.randomUUID().toString();
            String storedFilename = uuid + "_" + originalFilename;
            String storedPath = uploadDir + "/" + storedFilename;

            File dest = new File(storedPath);
            file.transferTo(dest);

            Document document = Document.builder()
                    .originalFilename(originalFilename)
                    .storedFilename(storedFilename)
                    .storedPath(storedPath)
                    .contentType(file.getContentType())
                    .size(file.getSize())
                    .createdAt(LocalDateTime.now())
                    .build();

            Document saved = documentRepository.save(document);

            return DocumentResponse.from(saved);

        } catch (IOException e) {
            throw new RuntimeException("파일 저장 중 오류가 발생했습니다.");
        }
    }

    // 파일 다운로드
    public ResponseEntity<Resource> downloadDocument(Long id) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 문서가 없습니다."));

        try {
            Resource resource = new UrlResource("file:" + document.getStoredPath());

            if (!resource.exists() || !resource.isReadable()) {
                throw new IllegalArgumentException("파일을 찾을 수 없습니다.");
            }

            // 한글 파일명
            String encodedFilename = URLEncoder.encode(document.getOriginalFilename(), StandardCharsets.UTF_8)
                    .replaceAll("\\+", "%20");

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(document.getContentType()))
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename*=UTF-8''" + encodedFilename)
                    .body(resource);

        } catch (MalformedURLException e) {
            throw new RuntimeException("파일 다운로드 중 오류가 발생했습니다.");
        }
    }

}