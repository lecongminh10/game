package com.voxel.server.service;

import com.voxel.server.client.AiServerClient;
import com.voxel.server.model.AiNpcDecisionRequest;
import com.voxel.server.model.NpcAction;
import com.voxel.server.model.NpcDecisionRequest;
import com.voxel.server.model.WorldState;
import org.springframework.stereotype.Service;

@Service
public class NpcService {
    private final AiServerClient aiServerClient;
    private final WorldService worldService;

    public NpcService(AiServerClient aiServerClient, WorldService worldService) {
        this.aiServerClient = aiServerClient;
        this.worldService = worldService;
    }

    public NpcAction getDecision(NpcDecisionRequest request) {
        AiNpcDecisionRequest aiRequest = buildAiRequest(request);
        try {
            NpcAction action = aiServerClient.requestDecision(aiRequest);
            if (action != null) {
                return action;
            }
        } catch (Exception ignored) {
        }
        return fallbackAction(request.getNpcId());
    }

    private AiNpcDecisionRequest buildAiRequest(NpcDecisionRequest request) {
        WorldState worldState = worldService.getWorldState();
        worldState.setNearbyPlayer(Boolean.TRUE);

        AiNpcDecisionRequest aiRequest = new AiNpcDecisionRequest();
        aiRequest.setNpcId(request.getNpcId());
        aiRequest.setNpcName("Borin");
        aiRequest.setPersonality("Thương nhân cẩn thận, thích trao đổi tài nguyên");
        aiRequest.setGoal("Kiếm tài nguyên và giao dịch với người chơi");
        aiRequest.setMemory("Người chơi từng hỏi mua gỗ.");
        aiRequest.setWorldState(worldState);
        aiRequest.setPlayerMessage(request.getPlayerMessage());
        return aiRequest;
    }

    private NpcAction fallbackAction(String npcId) {
        NpcAction action = new NpcAction();
        action.setNpcId(npcId != null ? npcId : "npc_001");
        action.setAction("talk");
        action.setMessage("Hiện tại tôi chưa thể suy nghĩ rõ, nhưng tôi vẫn ở đây.");
        action.setTarget("player");
        action.setReason("AI unavailable fallback");
        return action;
    }
}
