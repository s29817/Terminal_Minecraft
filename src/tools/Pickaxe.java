package tools;

import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Upgradable;

public class Pickaxe extends Tool implements Upgradable {
    private PickaxeType pickaxeType;
    private int durability;

    public Pickaxe() {
        this.pickaxeType = PickaxeType.WOODEN;
        this.durability = PickaxeType.WOODEN.getDurability();
    }

    public Pickaxe(PickaxeType pickaxeType) {
        this.pickaxeType = pickaxeType;
        this.durability = pickaxeType.getDurability();
    }

    public PickaxeType getPickaxeType() {
        return pickaxeType;
    }

    @Override
    public boolean use() {
        if (this.durability > 0) {
            this.durability--;
            return true;
        } else {
            System.out.println("This tool is too broken to use.");
            return false;
        }
    }

    @Override
    public double getAttackDamage() {
        return this.getPickaxeType().getDamage();
    }

    @Override
    public int getToolSpeed() {
        return this.getPickaxeType().getToolSpeed();
    }

    @Override
    public String toString() {
        return this.pickaxeType.getMaterial() + " Pickaxe D" + this.durability;
    }

    @Override
    public void repair() {
        this.durability = this.pickaxeType.getDurability();
    }

    @Override
    public void upgrade() {
        if (this.pickaxeType == PickaxeType.WOODEN) {
            this.pickaxeType = PickaxeType.STONE;
            this.durability = PickaxeType.STONE.getDurability();
        } else if (this.pickaxeType == PickaxeType.STONE) {
            this.pickaxeType = PickaxeType.IRON;
            this.durability = PickaxeType.IRON.getDurability();
        } else if (this.pickaxeType == PickaxeType.IRON) {
            this.pickaxeType = PickaxeType.GOLDEN;
            this.durability = PickaxeType.GOLDEN.getDurability();
        } else if (this.pickaxeType == PickaxeType.GOLDEN) {
            this.pickaxeType = PickaxeType.DIAMOND;
            this.durability = PickaxeType.DIAMOND.getDurability();
        } else if (this.pickaxeType == PickaxeType.DIAMOND) {
            System.out.println("This pickaxe can't be upgraded more.");
        }
    }

    @Override
    public void collect(WorldMap wm, Player player) {
        if (player.getInventory().size() < 36) {
            player.getInventory().add(this);
            WorldCell[][] worldCells = wm.getWorldMap();
            worldCells[player.getPosX()][player.getPosY()].removeItem(this);
        } else {
            System.out.println("The inventory is full.");
        }
    }

    @Override
    public void drop(WorldMap wm, Player player) {
        WorldCell[][] worldMap = wm.getWorldMap();
        worldMap[player.getPosX()][player.getPosY()].addItem(this);
        player.removeFromInventory(this);
    }
}
