package com.voxel.client.npc;

import com.jme3.math.Vector3f;

public class NPC {
    private final String id;
    private final String name;
    private final Vector3f position;

    public NPC(String id, String name, Vector3f position) {
        this.id = id;
        this.name = name;
        this.position = position;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Vector3f getPosition() {
        return position;
    }
}
