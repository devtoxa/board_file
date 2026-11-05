package com.example.board_file.controller;

import com.example.board_file.dto.BoardDTO;
import com.example.board_file.dto.UploadFileDTO;
import com.example.board_file.dto.UploadResultDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
public class FileController {

    @Value("${file.path}")
    private String uploadPath;

    @GetMapping("/")
    public String home() {
        return "/upload/uploadForm";
    }

    @PostMapping("/upload")
    public String upload(UploadFileDTO uploadFileDTO, BoardDTO boardDTO, Model model) {
        List<UploadResultDTO> list = new ArrayList<>();
        // upload 파일 있으면
        if (uploadFileDTO.getFiles() != null) {
            uploadFileDTO.getFiles().forEach(multipartFile -> {
                String originalFilename = multipartFile.getOriginalFilename();

                //file upload 이름 중복될떄 처리
                String uuid = UUID.randomUUID().toString();
                Path savePath = Paths.get(uploadPath, uuid + "_" + originalFilename);
                boolean image = false;
                try {
                    multipartFile.transferTo(savePath);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                list.add(UploadResultDTO.builder().uuid(uuid).filename(originalFilename).image(image).build());
            });
        }
        model.addAttribute("fileList", list);
        model.addAttribute("boardDTO", boardDTO);
        return "/upload/uploadResult";
    }
}
