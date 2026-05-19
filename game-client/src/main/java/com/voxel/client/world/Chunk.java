package com.voxel.client.world;

public class Chunk {
    public static final int SIZE = 16;
    public static final int HEIGHT = 64;

    private final BlockType[][][] blocks = new BlockType[SIZE][HEIGHT][SIZE];

    public Chunk() {
        generateFlat();
    }

    public void generateFlat() {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                for (int z = 0; z < SIZE; z++) {
                    if (y == 0) {
                        blocks[x][y][z] = BlockType.GRASS;
                    } else {
                        blocks[x][y][z] = BlockType.AIR;
                    }
                }
            }
        }
    }

    public BlockType getBlock(int x, int y, int z) {
        return blocks[x][y][z];
    }

    public void setBlock(int x, int y, int z, BlockType type) {
        blocks[x][y][z] = type;
    }
}
