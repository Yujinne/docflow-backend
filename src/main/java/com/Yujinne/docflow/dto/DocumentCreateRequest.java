package com.Yujinne.docflow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentCreateRequest {

    private String originalFilename;
    // storedFilename 자동 생성하기 위해 요청에서 제외
    // private String storedFilename;
    private String storedPath;
    private String contentType;
    private Long size;
    private String extractedText;
}