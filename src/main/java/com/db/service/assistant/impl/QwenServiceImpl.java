package com.db.service.assistant.impl;

import com.db.service.assistant.QwenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


public class QwenServiceImpl implements QwenService {
    @Value("${dashscope.api-key}")
    private String apiKey;

    public String chat(String prompt) {
        return null;
    }

}
