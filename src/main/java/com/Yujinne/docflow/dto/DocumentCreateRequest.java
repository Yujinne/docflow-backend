package com.Yujinne.docflow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentCreateRequest {

    private String originalFilename;
    private String storedFilename;
    private String storedPath;
    private String contentType;
    private Long size;
    private String extractedText;
}