package com.springfileupload.mvc;

import com.springfileupload.domain.Attachment;
import com.springfileupload.dto.AttachmentResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;

@RestController
@RequestMapping("/attachments")
@RequiredArgsConstructor
public class AttachmentController {

    private final UploadService uploadService;

    /** 상세 화면 (bytes)**/
    @GetMapping("/{id}/view")
    public ResponseEntity<Resource> detail(@PathVariable Long id, Model model) {
        Attachment a = uploadService.getAttachment(id);
        Path path = uploadService.resolveFilePath(a);
        Resource resource = uploadService.toResource(path);


        MediaType mediaType = guessMediaType(path);

        return ResponseEntity.ok()
                .contentType(mediaType)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "inline; filename=\"" + a.getOriginalFileName() + "\"")
                .body(resource);
    }

    private MediaType guessMediaType(Path path) {
        String name = path.getFileName().toString().toLowerCase();
        if (name.endsWith(".mp4")) return MediaType.parseMediaType("video/mp4");
        if (name.endsWith(".jpg") || name.endsWith(".jpeg")) return MediaType.IMAGE_JPEG;
        if (name.endsWith(".png")) return MediaType.IMAGE_PNG;
        if (name.endsWith(".pdf")) return MediaType.APPLICATION_PDF;
        return MediaType.APPLICATION_OCTET_STREAM;
    }
}
