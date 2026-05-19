package com.voxel.server.client;

import com.voxel.server.model.AiNpcDecisionRequest;
import com.voxel.server.model.NpcAction;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Component
public class AiServerClient {
    private final RestTemplate restTemplate;
    private final String aiServerUrl;

    public AiServerClient(RestTemplateBuilder builder, @Value("${ai.server.url}") String aiServerUrl) {
        this.aiServerUrl = aiServerUrl;
        this.restTemplate = builder
                .setConnectTimeout(Duration.ofSeconds(3))
                .setReadTimeout(Duration.ofSeconds(5))
                .build();
    }

    public NpcAction requestDecision(AiNpcDecisionRequest request) {
        String url = aiServerUrl + "/ai/npc/decision";
        HttpEntity<AiNpcDecisionRequest> entity = new HttpEntity<>(request);
        ResponseEntity<NpcAction> response = restTemplate.exchange(url, HttpMethod.POST, entity, NpcAction.class);
        return response.getBody();
    }
}
