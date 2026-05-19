package com.voxel.server.controller;

import com.voxel.server.model.WorldState;
import com.voxel.server.service.WorldService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WorldController {
    private final WorldService worldService;

    public WorldController(WorldService worldService) {
        this.worldService = worldService;
    }

    @GetMapping("/world/state")
    public WorldState getWorldState() {
        return worldService.getWorldState();
    }
}
