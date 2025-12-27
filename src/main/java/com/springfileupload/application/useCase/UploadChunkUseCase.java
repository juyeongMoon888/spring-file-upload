package com.springfileupload.application.useCase;

import com.springfileupload.domain.UploadSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UploadChunkUseCase {
    private final UploadSessionRepository uploadSessionRepository;
}
