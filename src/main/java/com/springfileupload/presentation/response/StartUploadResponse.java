package com.springfileupload.presentation.response;

import com.springfileupload.application.result.StartUploadResult;
import lombok.Builder;

@Builder
public record StartUploadResponse(
        String uploadId,
        Long declaredTotalSize,
        Long nextOffset,
        Long maxChunkSize
) {
    public static StartUploadResponse from(StartUploadResult result) {
        return StartUploadResponse.builder()
                .uploadId(result.uploadId())
                .declaredTotalSize(result.declaredTotalSize())
                .nextOffset(result.nextOffset())
                .maxChunkSize(result.maxChunkSize())
                .build();
    }
}
