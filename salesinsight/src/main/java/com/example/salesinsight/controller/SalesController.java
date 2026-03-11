package com.example.salesinsight.controller;

import com.example.salesinsight.service.SalesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class SalesController {

    @Autowired
    SalesService salesService;

    @PostMapping("/analyze")
    public String analyze(
            @RequestParam("file") MultipartFile file,
            @RequestParam("email") String email
    ) throws Exception {

        return salesService.processFile(file,email);
    }
}