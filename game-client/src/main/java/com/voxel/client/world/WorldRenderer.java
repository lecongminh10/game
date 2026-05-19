package com.voxel.client.world;

import com.jme3.asset.AssetManager;
import com.jme3.material.Material;
import com.jme3.math.ColorRGBA;
import com.jme3.math.Vector3f;
import com.jme3.scene.Geometry;
import com.jme3.scene.Node;
import com.jme3.scene.shape.Box;

public class WorldRenderer {
    private final AssetManager assetManager;

    public WorldRenderer(AssetManager assetManager) {
        this.assetManager = assetManager;
    }

    public Node buildWorldNode(VoxelWorld world) {
        Node worldNode = new Node("VoxelWorld");
        Chunk chunk = world.getChunk();

        for (int x = 0; x < Chunk.SIZE; x++) {
            for (int y = 0; y < Chunk.HEIGHT; y++) {
                for (int z = 0; z < Chunk.SIZE; z++) {
                    BlockType type = chunk.getBlock(x, y, z);
                    if (type == BlockType.AIR) {
                        continue;
                    }
                    Geometry block = buildBlock(type);
                    block.setLocalTranslation(new Vector3f(x, y, z));
                    worldNode.attachChild(block);
                }
            }
        }

        return worldNode;
    }

    private Geometry buildBlock(BlockType type) {
        Box box = new Box(0.5f, 0.5f, 0.5f);
        Geometry geometry = new Geometry("Block", box);
        Material material = new Material(assetManager, "Common/MatDefs/Misc/Unshaded.j3md");
        material.setColor("Color", colorFor(type));
        geometry.setMaterial(material);
        return geometry;
    }

    private ColorRGBA colorFor(BlockType type) {
        return switch (type) {
            case GRASS -> new ColorRGBA(0.2f, 0.7f, 0.2f, 1f);
            case DIRT -> new ColorRGBA(0.5f, 0.3f, 0.1f, 1f);
            case STONE -> ColorRGBA.Gray;
            case WOOD -> new ColorRGBA(0.6f, 0.4f, 0.2f, 1f);
            case WATER -> new ColorRGBA(0.2f, 0.4f, 0.8f, 0.8f);
            default -> ColorRGBA.White;
        };
    }
}
