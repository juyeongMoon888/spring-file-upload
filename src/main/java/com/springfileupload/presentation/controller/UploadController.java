package com.springfileupload.presentation.controller;

import com.springfileupload.application.result.StartUploadResult;
import com.springfileupload.application.useCase.StartUploadUseCase;
import com.springfileupload.presentation.request.StartUploadRequest;
import com.springfileupload.presentation.response.StartUploadResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UploadController {

    private final StartUploadUseCase startUploadUseCase;

    @PostMapping("/uploads")
    public ResponseEntity<?> create (@RequestBody StartUploadRequest req,
                                     @RequestHeader("X-User-Id") String ownerUserId) {

        StartUploadResult result = startUploadUseCase.create(req, ownerUserId);
        StartUploadResponse.from(result);
        return ResponseEntity.ok();
    }

    @GetMapping("/uploads/{uploadId}")

    @PostMapping("/uploads/{uploadId}")

}
