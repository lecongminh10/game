package com.voxel.server.controller;

import com.voxel.server.model.NpcAction;
import com.voxel.server.model.NpcDecisionRequest;
import com.voxel.server.service.NpcService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NpcController {
    private final NpcService npcService;

    public NpcController(NpcService npcService) {
        this.npcService = npcService;
    }

    @PostMapping("/npc/decision")
    public NpcAction decide(@RequestBody NpcDecisionRequest request) {
        return npcService.getDecision(request);
    }
}
