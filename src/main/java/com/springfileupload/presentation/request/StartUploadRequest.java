package com.springfileupload.presentation.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record StartUploadRequest(
        @NotBlank
        String originalFileName,

        @NotNull
        Long declaredToTalSize
) {
}
