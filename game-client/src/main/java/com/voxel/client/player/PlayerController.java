package com.voxel.client.player;

import com.jme3.asset.AssetManager;
import com.jme3.input.InputManager;
import com.jme3.input.KeyInput;
import com.jme3.input.controls.ActionListener;
import com.jme3.input.controls.KeyTrigger;
import com.jme3.material.Material;
import com.jme3.math.ColorRGBA;
import com.jme3.math.Vector3f;
import com.jme3.scene.Geometry;
import com.jme3.scene.Node;
import com.jme3.scene.shape.Box;

public class PlayerController implements ActionListener {
    private static final String MOVE_FORWARD = "MoveForward";
    private static final String MOVE_BACK = "MoveBack";
    private static final String MOVE_LEFT = "MoveLeft";
    private static final String MOVE_RIGHT = "MoveRight";

    private final Node playerNode;
    private final InputManager inputManager;
    private boolean forward;
    private boolean back;
    private boolean left;
    private boolean right;
    private float speed = 4f;

    public PlayerController(AssetManager assetManager, InputManager inputManager) {
        this.inputManager = inputManager;
        this.playerNode = createPlayerNode(assetManager);
        registerInput();
    }

    public Node getPlayerNode() {
        return playerNode;
    }

    public void update(float tpf) {
        Vector3f direction = new Vector3f();
        if (forward) {
            direction.addLocal(0f, 0f, -1f);
        }
        if (back) {
            direction.addLocal(0f, 0f, 1f);
        }
        if (left) {
            direction.addLocal(-1f, 0f, 0f);
        }
        if (right) {
            direction.addLocal(1f, 0f, 0f);
        }

        if (direction.lengthSquared() > 0f) {
            direction.normalizeLocal().multLocal(speed * tpf);
            playerNode.move(direction);
        }
    }

    private Node createPlayerNode(AssetManager assetManager) {
        Box box = new Box(0.4f, 0.9f, 0.4f);
        Geometry geometry = new Geometry("Player", box);
        Material material = new Material(assetManager, "Common/MatDefs/Misc/Unshaded.j3md");
        material.setColor("Color", ColorRGBA.Orange);
        geometry.setMaterial(material);

        Node node = new Node("PlayerNode");
        node.attachChild(geometry);
        node.setLocalTranslation(new Vector3f(2f, 1f, 2f));
        return node;
    }

    private void registerInput() {
        inputManager.addMapping(MOVE_FORWARD, new KeyTrigger(KeyInput.KEY_W));
        inputManager.addMapping(MOVE_BACK, new KeyTrigger(KeyInput.KEY_S));
        inputManager.addMapping(MOVE_LEFT, new KeyTrigger(KeyInput.KEY_A));
        inputManager.addMapping(MOVE_RIGHT, new KeyTrigger(KeyInput.KEY_D));
        inputManager.addListener(this, MOVE_FORWARD, MOVE_BACK, MOVE_LEFT, MOVE_RIGHT);
    }

    @Override
    public void onAction(String name, boolean isPressed, float tpf) {
        switch (name) {
            case MOVE_FORWARD -> forward = isPressed;
            case MOVE_BACK -> back = isPressed;
            case MOVE_LEFT -> left = isPressed;
            case MOVE_RIGHT -> right = isPressed;
            default -> {
            }
        }
    }
}
