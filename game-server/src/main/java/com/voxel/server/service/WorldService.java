package com.voxel.server.service;

import com.voxel.server.model.WorldState;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorldService {
    public WorldState getWorldState() {
        WorldState state = new WorldState();
        state.setTimeOfDay("morning");
        state.setWeather("clear");
        state.setNearbyBlocks(List.of("GRASS", "DIRT", "STONE"));
        state.setNearbyPlayer(null);
        return state;
    }
}
