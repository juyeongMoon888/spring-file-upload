package com.springfileupload;

import com.springfileupload.domain.Attachment;
import lombok.Builder;

@Builder
public record StoredFile(
        String originalFileName,
        String fileKey,
        String fileUrl,
        Long id
) {
    public static StoredFile from(Attachment attachment) {
        return StoredFile.builder()
                .originalFileName(attachment.getOriginalFileName())
                .fileKey(attachment.getFileKey())
                .fileUrl(attachment.getFileUrl())
                .id(attachment.getId())
                .build();
    }
}
