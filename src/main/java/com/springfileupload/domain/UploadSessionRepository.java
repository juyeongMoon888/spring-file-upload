package com.springfileupload.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UploadSessionRepository {
    Optional<UploadSession> findById(String uploadId);

    Object save(UploadSession session);
}
