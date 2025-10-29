package tools;

import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Upgradable;

public class Axe extends Tool implements Upgradable {
    private AxeType axeType;
    private int durability;

    public Axe() {
        this.axeType = AxeType.WOODEN;
        this.durability = AxeType.WOODEN.getDurability();
    }

    public Axe(AxeType axeType) {
        this.axeType = axeType;
        this.durability = axeType.getDurability();
    }

    @Override
    public void repair() {
        this.durability = this.axeType.getDurability();
    }

    @Override
    public void upgrade() {
        if (this.axeType == AxeType.WOODEN) {
            this.axeType = AxeType.STONE;
            this.durability = AxeType.STONE.getDurability();
        } else if (this.axeType == AxeType.STONE) {
            this.axeType = AxeType.IRON;
            this.durability = AxeType.IRON.getDurability();
        } else if (this.axeType == AxeType.IRON) {
            this.axeType = AxeType.GOLDEN;
            this.durability = AxeType.GOLDEN.getDurability();
        } else if (this.axeType == AxeType.GOLDEN) {
            this.axeType = AxeType.DIAMOND;
            this.durability = AxeType.DIAMOND.getDurability();
        } else if (this.axeType == AxeType.DIAMOND) {
            System.out.println("This axe can't be upgraded more.");
        }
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
        return this.axeType.getDamage();
    }

    @Override
    public int getToolSpeed() {
        return this.axeType.getToolSpeed();
    }

    @Override
    public String toString() {
        return this.axeType.getMaterial() + " Axe D" + this.durability;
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
