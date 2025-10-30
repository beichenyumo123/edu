package com.db.service.main.impl;

import com.db.service.main.UploadService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;
@Service
public class UploadServiceImpl implements UploadService {
    @Override
    public String upload(MultipartFile file) throws IOException {
        String org=file.getOriginalFilename();
        String name= null;
        if (org != null) {
            name = UUID.randomUUID().toString()+org.substring(org.lastIndexOf('.'));
        }

        String path="http://localhost:8080/files/"+name;
        file.transferTo(new File("M:/File/"+name));

        return path;
    }
}
