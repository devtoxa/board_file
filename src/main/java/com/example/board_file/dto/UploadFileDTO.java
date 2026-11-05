package com.example.board_file.dto;


import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Getter @Setter
public class UploadFileDTO {
    private List<MultipartFile> files;
}
