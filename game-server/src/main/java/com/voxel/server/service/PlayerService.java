package com.voxel.server.service;

import com.voxel.server.model.PlayerState;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PlayerService {
    private final Map<String, PlayerState> players = new ConcurrentHashMap<>();

    public void saveState(PlayerState state) {
        if (state == null || state.getPlayerId() == null) {
            return;
        }
        players.put(state.getPlayerId(), state);
    }

    public PlayerState getState(String playerId) {
        return players.get(playerId);
    }
}
