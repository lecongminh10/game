package com.voxel.client;

import com.jme3.app.SimpleApplication;
import com.jme3.light.AmbientLight;
import com.jme3.light.DirectionalLight;
import com.jme3.math.ColorRGBA;
import com.jme3.math.Vector3f;
import com.jme3.scene.Node;
import com.voxel.client.network.GameApiClient;
import com.voxel.client.network.NpcDecisionResponse;
import com.voxel.client.npc.NPC;
import com.voxel.client.npc.NPCRenderer;
import com.voxel.client.player.PlayerController;
import com.voxel.client.world.VoxelWorld;
import com.voxel.client.world.WorldRenderer;

public class MainGame extends SimpleApplication {
    private Node playerNode;
    private PlayerController playerController;
    private NPC npc;
    private boolean decisionRequested;

    public static void main(String[] args) {
        MainGame app = new MainGame();
        app.start();
    }

    @Override
    public void simpleInitApp() {
        setupLighting();
        setupWorld();
        setupPlayer();
        setupNpc();
        setupCamera();
        requestNpcDecision();
    }

    @Override
    public void simpleUpdate(float tpf) {
        playerController.update(tpf);
        followCamera();
    }

    private void setupLighting() {
        AmbientLight ambient = new AmbientLight();
        ambient.setColor(ColorRGBA.White.mult(0.7f));
        rootNode.addLight(ambient);

        DirectionalLight sun = new DirectionalLight();
        sun.setDirection(new Vector3f(-1f, -2f, -1f).normalizeLocal());
        sun.setColor(ColorRGBA.White);
        rootNode.addLight(sun);
    }

    private void setupWorld() {
        VoxelWorld world = new VoxelWorld();
        WorldRenderer renderer = new WorldRenderer(assetManager);
        rootNode.attachChild(renderer.buildWorldNode(world));
    }

    private void setupPlayer() {
        playerController = new PlayerController(assetManager, inputManager);
        playerNode = playerController.getPlayerNode();
        rootNode.attachChild(playerNode);
    }

    private void setupNpc() {
        npc = new NPC("npc_001", "Borin", new Vector3f(4f, 1f, 4f));
        NPCRenderer npcRenderer = new NPCRenderer(assetManager);
        rootNode.attachChild(npcRenderer.buildNpcNode(npc));
    }

    private void setupCamera() {
        cam.setLocation(new Vector3f(0f, 6f, 10f));
        cam.lookAt(Vector3f.ZERO, Vector3f.UNIT_Y);
    }

    private void followCamera() {
        Vector3f playerPos = playerNode.getLocalTranslation();
        Vector3f camPos = playerPos.add(0f, 6f, 10f);
        cam.setLocation(camPos);
        cam.lookAt(playerPos, Vector3f.UNIT_Y);
    }

    private void requestNpcDecision() {
        if (decisionRequested) {
            return;
        }
        decisionRequested = true;
        GameApiClient client = new GameApiClient();
        new Thread(() -> {
            NpcDecisionResponse response = client.requestNpcDecision("npc_001", "player_001", "Bạn có bán gỗ không?");
            if (response != null && response.getMessage() != null) {
                System.out.println("NPC " + npc.getName() + ": " + response.getMessage());
            } else {
                System.out.println("NPC " + npc.getName() + ": ...");
            }
        }).start();
    }
}
