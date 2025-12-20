package com.springfileupload;

import lombok.Builder;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
@Builder
public record UploadFile(
        MultipartFile multipartFile,
        String originalFileName
) {
    public static UploadFile from(MultipartFile multipartFile, String originalFileName) throws IOException {
        return UploadFile.builder()
                .originalFileName(originalFileName)
                .multipartFile(multipartFile)
                .build();
    }

    public void transferTo(File dest) throws Exception {
        multipartFile.transferTo(dest);
    }
}
