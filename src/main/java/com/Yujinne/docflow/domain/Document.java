package com.Yujinne.docflow.domain;

import jakarta.persistence.*;       // JPA
import lombok.*;                    // Lombok

import java.time.LocalDateTime;     // 날짜 저장용

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String originalFilename;

    @Column(nullable = false, unique = true)
    private String storedFilename;

    @Column(nullable = false)
    private String storedPath;

    private String contentType;

    private Long size;

    @Column(columnDefinition = "TEXT")
    private String extractedText;

    private LocalDateTime createdAt;
}