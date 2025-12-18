package com.springfileupload.mvc;

import com.springfileupload.UploadFile;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@RequestMapping("/upload")
public class controller {

    /** 첨부파일 화면 **/
    @GetMapping
    public String uploadForm() {
        return "upload/form";
    }

    /** 업로드 화면 **/
    @PostMapping(
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String upload(@RequestParam("file") MultipartFile file, Model model) throws IOException {
        UploadFile uploadFile = UploadFile.from(file);
        StoredFile saved = service.save(uploadFile);
        model.addAttribute()
        return "redirect:/upload";
    }
}
