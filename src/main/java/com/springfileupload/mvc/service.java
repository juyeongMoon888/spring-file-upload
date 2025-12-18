package com.springfileupload.mvc;

import com.springfileupload.UploadFile;
import com.springfileupload.domain.Attachment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class service {

    private final repository repository;
    private static final String DIRECTORY_FORMAT =
            "resources/attachment/%s.%s";

    /** 파일 저장 서비스 **/
    public String save(UploadFile uploadFile) {

        String fileKey = generateFilePath(uploadFile.originalFileName());
        String fileUrl = generateFileUrl(fileKey);

        Attachment attachment = Attachment.builder()
                .originalFileName(uploadFile.originalFileName())
                .fileKey(fileKey)
                .fileUrl()
                .build();
        repository.save(attachment);
    }

    private String generateFileUrl(String originalFileName) {

    }


    private String generateFilePath(String originalFileName) {
            String extension = extractExtension(originalFileName);
            String uuid = UUID.randomUUID().toString();

            return String.format(
                    DIRECTORY_FORMAT,
                    uuid,
                    extension.toLowerCase()
            );
    }

    private String extractExtension(String originalFileName) {

    }
}
