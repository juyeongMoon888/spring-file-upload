package com.springfileupload.application.useCase;

import com.springfileupload.application.result.StartUploadResult;
import com.springfileupload.domain.UploadSession;
import com.springfileupload.domain.UploadSessionRepository;
import com.springfileupload.presentation.request.StartUploadRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StartUploadUseCase {

    private final UploadSessionRepository sessionRepository;

    private final Path baseDir = Path.of("files","temp-uploads"); // 설정 주입으로 바꾸기
    private static final long MAX_CHUNK_SIZE = 5L * 1024 * 1024;

    public StartUploadResult create(StartUploadRequest req, String ownerUserId) {
        if (ownerUserId == null || ownerUserId.isBlank()) {
            throw new IllegalArgumentException("ownerUserId is required");
        }

        Long declaredToTalSize = req.declaredToTalSize();
        String originalFileName = req.originalFileName();

        String ext = extractExt(originalFileName);

        if (!ext.isEmpty()) {
            throw new IllegalArgumentException("blocked extension: " + ext);
        }

        String uploadId = UUID.randomUUID().toString();

        Path tempFilePath = baseDir.resolve("tmp-" + uploadId + ".bin");

        UploadSession session = new UploadSession(uploadId, ownerUserId, declaredToTalSize, tempFilePath.toString());

        sessionRepository.save(session);

        return StartUploadResult.from(session, MAX_CHUNK_SIZE);
    }

    private static String extractExt(String fileName) {
        if (fileName == null) return "";
        String name = fileName.trim();
        int dot = name.lastIndexOf('.');
        if (dot < 0 || dot == name.length() - 1) return "";
        return name.substring(dot + 1).toLowerCase();
    }
}
