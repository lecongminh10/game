package com.voxel.ai.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.voxel.ai.model.OllamaRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Component
public class OllamaClient {
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    private final String ollamaUrl;
    private final String ollamaModel;

    public OllamaClient(RestTemplateBuilder builder,
                        ObjectMapper objectMapper,
                        @Value("${ollama.url}") String ollamaUrl,
                        @Value("${ollama.model}") String ollamaModel) {
        this.objectMapper = objectMapper;
        this.ollamaUrl = ollamaUrl;
        this.ollamaModel = ollamaModel;
        this.restTemplate = builder
                .setConnectTimeout(Duration.ofSeconds(3))
                .setReadTimeout(Duration.ofSeconds(10))
                .build();
    }

    public String generate(String prompt) {
        String url = ollamaUrl + "/api/generate";
        OllamaRequest request = new OllamaRequest();
        request.setModel(ollamaModel);
        request.setPrompt(prompt);
        request.setStream(false);

        HttpEntity<OllamaRequest> entity = new HttpEntity<>(request);
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
        if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
            return null;
        }

        try {
            JsonNode json = objectMapper.readTree(response.getBody());
            JsonNode responseNode = json.get("response");
            return responseNode != null ? responseNode.asText() : null;
        } catch (Exception ignored) {
            return null;
        }
    }
}
