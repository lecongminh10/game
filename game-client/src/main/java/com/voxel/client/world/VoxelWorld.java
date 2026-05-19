package com.voxel.client.world;

public class VoxelWorld {
    private final Chunk chunk;

    public VoxelWorld() {
        this.chunk = new Chunk();
    }

    public Chunk getChunk() {
        return chunk;
    }
}
