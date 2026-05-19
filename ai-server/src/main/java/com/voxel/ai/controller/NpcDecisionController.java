package com.voxel.ai.controller;

import com.voxel.ai.model.NpcDecisionRequest;
import com.voxel.ai.model.NpcDecisionResponse;
import com.voxel.ai.service.NpcAgentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NpcDecisionController {
    private final NpcAgentService npcAgentService;

    public NpcDecisionController(NpcAgentService npcAgentService) {
        this.npcAgentService = npcAgentService;
    }

    @PostMapping("/ai/npc/decision")
    public NpcDecisionResponse decide(@RequestBody NpcDecisionRequest request) {
        return npcAgentService.decide(request);
    }
}
