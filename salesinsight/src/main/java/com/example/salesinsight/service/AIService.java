package com.example.salesinsight.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class AIService {

    @Value("${groq.api.key}")
    String apiKey;

    public String generateSummary(String data){

        RestTemplate rest = new RestTemplate();

        String prompt = "Generate professional sales summary from this CSV:\n" + data;

        Map<String,Object> body = new HashMap<>();

        body.put("model","llama3-8b-8192");

        body.put("messages", List.of(
                Map.of("role","user","content",prompt)
        ));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity entity = new HttpEntity(body,headers);

        ResponseEntity<String> response =
                rest.postForEntity(
                        "https://api.groq.com/openai/v1/chat/completions",
                        entity,
                        String.class
                );

        return response.getBody();
    }
}