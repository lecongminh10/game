package com.voxel.client.network;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class GameApiClient {
    private static final String DEFAULT_BASE_URL = "http://localhost:8080";
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public GameApiClient() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(3))
                .build();
        this.objectMapper = new ObjectMapper();
    }

    public NpcDecisionResponse requestNpcDecision(String npcId, String playerId, String playerMessage) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("npcId", npcId);
            payload.put("playerId", playerId);
            payload.put("playerMessage", playerMessage);

            String json = objectMapper.writeValueAsString(payload);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(getBaseUrl() + "/npc/decision"))
                    .timeout(Duration.ofSeconds(5))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() / 100 != 2) {
                return null;
            }
            return objectMapper.readValue(response.body(), NpcDecisionResponse.class);
        } catch (Exception ignored) {
            return null;
        }
    }

    private String getBaseUrl() {
        String env = System.getenv("GAME_SERVER_URL");
        return env != null && !env.isBlank() ? env : DEFAULT_BASE_URL;
    }
}
