package com.voxel.server.model;

import java.util.List;

public class WorldState {
    private String timeOfDay;
    private String weather;
    private List<String> nearbyBlocks;
    private Boolean nearbyPlayer;

    public String getTimeOfDay() {
        return timeOfDay;
    }

    public void setTimeOfDay(String timeOfDay) {
        this.timeOfDay = timeOfDay;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public List<String> getNearbyBlocks() {
        return nearbyBlocks;
    }

    public void setNearbyBlocks(List<String> nearbyBlocks) {
        this.nearbyBlocks = nearbyBlocks;
    }

    public Boolean getNearbyPlayer() {
        return nearbyPlayer;
    }

    public void setNearbyPlayer(Boolean nearbyPlayer) {
        this.nearbyPlayer = nearbyPlayer;
    }
}
