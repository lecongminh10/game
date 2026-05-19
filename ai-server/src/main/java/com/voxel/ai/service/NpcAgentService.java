package com.voxel.ai.service;

import com.voxel.ai.model.NpcDecisionRequest;
import com.voxel.ai.model.NpcDecisionResponse;
import org.springframework.stereotype.Service;

@Service
public class NpcAgentService {
    private final PromptBuilder promptBuilder;
    private final OllamaClient ollamaClient;
    private final ActionParser actionParser;

    public NpcAgentService(PromptBuilder promptBuilder, OllamaClient ollamaClient, ActionParser actionParser) {
        this.promptBuilder = promptBuilder;
        this.ollamaClient = ollamaClient;
        this.actionParser = actionParser;
    }

    public NpcDecisionResponse decide(NpcDecisionRequest request) {
        try {
            String prompt = promptBuilder.buildPrompt(request);
            String rawResponse = ollamaClient.generate(prompt);
            NpcDecisionResponse parsed = actionParser.parseDecision(rawResponse);
            if (parsed != null) {
                return parsed;
            }
        } catch (Exception ignored) {
        }
        return fallback(request.getNpcId());
    }

    private NpcDecisionResponse fallback(String npcId) {
        NpcDecisionResponse response = new NpcDecisionResponse();
        response.setNpcId(npcId != null ? npcId : "npc_001");
        response.setAction("talk");
        response.setMessage("Hiện tại tôi chưa thể suy nghĩ rõ, nhưng tôi vẫn ở đây.");
        response.setTarget("player");
        response.setReason("AI unavailable fallback");
        return response;
    }
}
