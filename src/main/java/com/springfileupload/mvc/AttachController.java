package com.springfileupload.mvc;

import com.springfileupload.StoredFile;
import com.springfileupload.UploadFile;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/upload")
@RequiredArgsConstructor
public class AttachController {

    private final UploadService uploadService;

    /** 첨부파일 화면 **/
    @GetMapping
    public String uploadForm() {
        return "upload/form";
    }

    /** 업로드 화면 **/
    @PostMapping(
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String upload(@RequestParam("file") MultipartFile file, RedirectAttributes ra) throws Exception {
        UploadFile uploadFile = UploadFile.from(file, file.getOriginalFilename());
        StoredFile savedFile = uploadService.save(uploadFile);
        ra.addFlashAttribute("savedFile", savedFile);
        ra.addFlashAttribute("message", "업로드 성공");

        return "redirect:/attachments/" + savedFile.id() + "/view";
    }
}
