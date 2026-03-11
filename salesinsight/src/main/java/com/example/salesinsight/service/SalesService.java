package com.example.salesinsight.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class SalesService {

    @Autowired
    AIService aiService;

    @Autowired
    EmailService emailService;

    public String processFile(MultipartFile file,String email) throws Exception {

        String csvData = new String(file.getBytes());

        String summary = aiService.generateSummary(csvData);

        emailService.sendEmail(email,summary);

        return summary;
    }
}