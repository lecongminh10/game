package com.voxel.server.controller;

import com.voxel.server.model.PlayerState;
import com.voxel.server.service.PlayerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PlayerController {
    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @PostMapping("/player/state")
    public Map<String, Object> updateState(@RequestBody PlayerState state) {
        playerService.saveState(state);
        return Map.of("success", true);
    }
}
