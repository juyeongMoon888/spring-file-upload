package com.springfileupload.domain;

import com.springfileupload.common.domain.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@Table(name = "upload_session")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class UploadSession extends BaseTimeEntity {
    @Id
    @Column(name = "upload_id", length = 36, nullable = false, updatable = false)
    private String uploadId; // UUID string

    @Column(name = "declared_total_size", nullable = false)
    private long declaredTotalSize;

    @Column(name = "next_offset", nullable = false)
    private long nextOffset; // uploadedBytes로 써도 됨 (의미 동일)

    @Column(name = "temp_file_path", nullable = false, length = 500)
    private String tempFilePath;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UploadSessionStatus status;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @Column(name = "owner_user_id", nullable = false, length = 100)
    private String ownerUserId; // from X-User-Id (gateway)

    public UploadSession (String uploadId, String ownerUserId, Long declaredToTalSize, String tempFilePath){
        this.uploadId = uploadId;
        this.ownerUserId = ownerUserId;
        this.declaredTotalSize = declaredToTalSize;
        this.status = UploadSessionStatus.UPLOADING;
        this.tempFilePath = tempFilePath;
        this.nextOffset = 0;
    }
}
