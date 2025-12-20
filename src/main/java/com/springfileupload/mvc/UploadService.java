package com.springfileupload.mvc;

import com.springfileupload.StoredFile;
import com.springfileupload.UploadFile;
import com.springfileupload.domain.Attachment;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UploadService {

    @Value("${file.storage.public-url-prefix}")
    private String publicUrlPrefix;

    @Value("${file.storage.base-path}")
    private String basePath;

    private final AttachmentRepository repository;

    private static final String DIRECTORY_FORMAT =
            "%s.%s";

    /** 파일 저장 서비스 **/
    public StoredFile save(UploadFile uploadFile) throws Exception {

        String fileKey = generateFilePath(uploadFile.originalFileName());
        Path targetPath = Paths.get(basePath).resolve(fileKey).normalize();

        // 폴더 없으면 생성
        Files.createDirectories(targetPath.getParent());
        // 실제 파일 저장
        uploadFile.transferTo(targetPath.toFile());

        String fileUrl = generateFileUrl(fileKey);

        Attachment attachment = Attachment.builder()
                .originalFileName(uploadFile.originalFileName())
                .fileKey(fileKey)
                .fileUrl(fileUrl)
                .build();
        repository.save(attachment);

        return StoredFile.from(attachment);
    }

    /** 파일 조회 **/
    public Attachment getAttachment(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("파일을 찾을 수 없습니다."));
    }

    public Path resolveFilePath(Attachment a) {
        Path base = Paths.get(basePath).toAbsolutePath().normalize();
        Path resolved = base.resolve(a.getFileKey()).normalize();

        if (!resolved.startsWith(base)) {
            throw new RuntimeException("허용되지 않은 fileKey 입니다. fileKey=" + a.getFileKey());
        }
        return resolved;
    }

    public Resource toResource(Path path) {
        Resource resource = new FileSystemResource(path);
        if (!resource.exists()) {
            throw new RuntimeException("디스크에 파일이 없습니다. path=" + path);
        }
        return resource;
    }


    private String generateFileUrl(String fileKey) {
        return publicUrlPrefix + "/" + fileKey;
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

    private String extractExtension(String fileName) {
        int idx = fileName.lastIndexOf(".");
        return fileName.substring(idx + 1);
    }
}
