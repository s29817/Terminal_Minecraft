package gameplay;

import blocks.Block;
import blocks.GrassBlock;
import blocks.Gravel;
import blocks.Sand;
import entities.*;
import interfaces.Collectable;

import java.util.ArrayList;

public class WorldCell {
    private final ArrayList<Collectable> items;
    private Block block;
    private Entity entity;
    private boolean isPlayerPresent;

    public WorldCell() {
        if (Math.random() < 0.6) {
            this.block = new GrassBlock();
        } else if (Math.random() < 0.5) {
            this.block = new Sand();
        } else {
            this.block = new Gravel();
        }

        if (Math.random() < 0.01) {
            this.entity = new Cat();
        } else if (Math.random() < 0.01) {
            this.entity = new Chicken();
        } else if (Math.random() < 0.01) {
            this.entity = new Cow();
        } else if (Math.random() < 0.01) {
            this.entity = new Creeper();
        } else if (Math.random() < 0.01) {
            this.entity = new Creeper();
        } else if (Math.random() < 0.01) {
            this.entity = new Enderman();
        } else if (Math.random() < 0.01) {
            this.entity = new Pig();
        } else if (Math.random() < 0.01) {
            this.entity = new Sheep();
        } else if (Math.random() < 0.01) {
            this.entity = new Skeleton();
        } else if (Math.random() < 0.01) {
            this.entity = new Slime();
        } else if (Math.random() < 0.01) {
            this.entity = new Spider();
        } else if (Math.random() < 0.01) {
            this.entity = new Zombie();
        }

        this.items = new ArrayList<>();
    }

    public String toString() {
        return (this.block != null ? this.block.getCode() : "B") + (this.entity != null ? this.entity.getCode() : " ") + (items.isEmpty() ? " " : "*");
    }

    public Block getBlock() {
        return this.block;
    }

    public void setBlock(Block block) {
        this.block = block;
    }

    public Entity getEntity() {
        return this.entity;
    }

    public void setEntity(Entity entity) {
        this.entity = entity;
    }

    public ArrayList<Collectable> getItems() {
        return this.items;
    }

    public void addItem(Collectable o) {
        this.items.add(o);
    }

    public void removeItem(Collectable o) {
        this.items.remove(o);
    }

    public boolean isPlayerPresent() {
        return this.isPlayerPresent;
    }

    public void setPlayerPresent(boolean playerPresent) {
        this.isPlayerPresent = playerPresent;
    }

    public void describe() {
        if (this.block == null) {
            System.out.println("You see an impenetrable Bedrock.");
        } else {
            System.out.println("There is a " + this.block.getName() + " block here.");
        }
        if (this.entity != null) {
            this.entity.getStatus();
        }
        if (!this.items.isEmpty()) {
            System.out.println("Some items are lying around waiting to be collected.");
        }
    }
}
