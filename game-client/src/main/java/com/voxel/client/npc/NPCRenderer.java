package com.voxel.client.npc;

import com.jme3.asset.AssetManager;
import com.jme3.material.Material;
import com.jme3.math.ColorRGBA;
import com.jme3.scene.Geometry;
import com.jme3.scene.Node;
import com.jme3.scene.shape.Box;

public class NPCRenderer {
    private final AssetManager assetManager;

    public NPCRenderer(AssetManager assetManager) {
        this.assetManager = assetManager;
    }

    public Node buildNpcNode(NPC npc) {
        Box box = new Box(0.4f, 0.9f, 0.4f);
        Geometry geometry = new Geometry("NPC", box);
        Material material = new Material(assetManager, "Common/MatDefs/Misc/Unshaded.j3md");
        material.setColor("Color", ColorRGBA.Cyan);
        geometry.setMaterial(material);

        Node node = new Node("NPCNode");
        node.attachChild(geometry);
        node.setLocalTranslation(npc.getPosition());
        return node;
    }
}
