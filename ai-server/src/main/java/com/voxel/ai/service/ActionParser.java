package com.voxel.ai.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.voxel.ai.model.NpcDecisionResponse;
import org.springframework.stereotype.Component;

@Component
public class ActionParser {
    private final ObjectMapper objectMapper;

    public ActionParser(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public NpcDecisionResponse parseDecision(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }

        String json = extractJson(raw);
        if (json == null) {
            return null;
        }

        try {
            return objectMapper.readValue(json, NpcDecisionResponse.class);
        } catch (Exception ignored) {
            return null;
        }
    }

    private String extractJson(String raw) {
        int start = raw.indexOf('{');
        int end = raw.lastIndexOf('}');
        if (start < 0 || end < 0 || end <= start) {
            return null;
        }
        return raw.substring(start, end + 1);
    }
}
