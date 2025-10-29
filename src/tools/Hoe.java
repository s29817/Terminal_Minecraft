package tools;

import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Upgradable;

public class Hoe extends Tool implements Upgradable {
    private HoeType hoeType;
    private int durability;

    public Hoe() {
        this.hoeType = HoeType.WOODEN;
        this.durability = HoeType.WOODEN.getDurability();
    }

    public Hoe(HoeType hoeType) {
        this.durability = hoeType.getDurability();
        this.hoeType = hoeType;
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
        return this.hoeType.getDamage();
    }

    @Override
    public int getToolSpeed() {
        return this.hoeType.getToolSpeed();
    }

    @Override
    public String toString() {
        return this.hoeType.getMaterial() + " Hoe D" + this.durability;
    }

    @Override
    public void repair() {
        this.durability = this.hoeType.getDurability();
    }

    @Override
    public void upgrade() {
        if (this.hoeType == HoeType.WOODEN) {
            this.hoeType = HoeType.STONE;
            this.durability = HoeType.STONE.getDurability();
        } else if (this.hoeType == HoeType.STONE) {
            this.hoeType = HoeType.IRON;
            this.durability = HoeType.IRON.getDurability();
        } else if (this.hoeType == HoeType.IRON) {
            this.hoeType = HoeType.GOLDEN;
            this.durability = HoeType.GOLDEN.getDurability();
        } else if (this.hoeType == HoeType.GOLDEN) {
            this.hoeType = HoeType.DIAMOND;
            this.durability = HoeType.DIAMOND.getDurability();
        } else if (this.hoeType == HoeType.DIAMOND) {
            System.out.println("This hoe can't be upgraded more.");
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
