package com.voxel.ai.service;

import com.voxel.ai.model.NpcDecisionRequest;
import com.voxel.ai.model.WorldState;
import org.springframework.stereotype.Component;

@Component
public class PromptBuilder {
    public String buildPrompt(NpcDecisionRequest request) {
        WorldState worldState = request.getWorldState();
        String nearbyBlocks = worldState != null && worldState.getNearbyBlocks() != null
                ? String.join(", ", worldState.getNearbyBlocks())
                : "";

        return "Bạn là NPC trong game voxel sandbox 3D.\n\n"
                + "Thông tin NPC:\n"
                + "- ID: " + nullSafe(request.getNpcId()) + "\n"
                + "- Tên: " + nullSafe(request.getNpcName()) + "\n"
                + "- Tính cách: " + nullSafe(request.getPersonality()) + "\n"
                + "- Mục tiêu: " + nullSafe(request.getGoal()) + "\n"
                + "- Trí nhớ: " + nullSafe(request.getMemory()) + "\n\n"
                + "Trạng thái thế giới:\n"
                + "- Thời gian: " + nullSafe(worldState != null ? worldState.getTimeOfDay() : null) + "\n"
                + "- Thời tiết: " + nullSafe(worldState != null ? worldState.getWeather() : null) + "\n"
                + "- Block gần đó: " + nearbyBlocks + "\n"
                + "- Có player gần đó: " + (worldState != null ? worldState.getNearbyPlayer() : null) + "\n\n"
                + "Tin nhắn từ player:\n"
                + "\"" + nullSafe(request.getPlayerMessage()) + "\"\n\n"
                + "Bạn chỉ được trả về JSON hợp lệ.\n"
                + "Không giải thích thêm ngoài JSON.\n\n"
                + "Schema:\n"
                + "{\n"
                + "  \"npcId\": \"string\",\n"
                + "  \"action\": \"idle | talk | move | collect | trade\",\n"
                + "  \"message\": \"string\",\n"
                + "  \"target\": \"string\",\n"
                + "  \"reason\": \"string\"\n"
                + "}\n";
    }

    private String nullSafe(String value) {
        return value == null ? "" : value;
    }
}
