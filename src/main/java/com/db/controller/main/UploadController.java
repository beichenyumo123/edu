package com.db.controller.main;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.db.pojo.Result;
import com.db.service.main.UploadService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Slf4j
@RestController
@SaCheckLogin
public class UploadController {
    @Autowired
    private UploadService uploadService;
    @PostMapping("/upload")
    public Result<String> upload(MultipartFile file){
        try{
            return Result.success(uploadService.upload(file));
        } catch (IOException e) {
            return Result.error(e.getMessage());
        }
    }
}
