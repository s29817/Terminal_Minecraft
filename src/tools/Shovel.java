package tools;

import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Upgradable;

public class Shovel extends Tool implements Upgradable {
    private ShovelType shovelType;
    private int durability;

    public Shovel() {
        this.shovelType = ShovelType.WOODEN;
        this.durability = ShovelType.WOODEN.getDurability();
    }

    public Shovel(ShovelType shovelType) {
        this.shovelType = shovelType;
        this.durability = shovelType.getDurability();
    }

    public int getToolSpeed() {
        return this.getShovelType().getToolSpeed();
    }

    public double getAttackDamage() {
        return this.getShovelType().getDamage();
    }

    public ShovelType getShovelType() {
        return shovelType;
    }

    public void setShovelType(ShovelType shovelType) {
        this.shovelType = shovelType;
    }

    @Override
    public void upgrade() {
        if (this.shovelType == ShovelType.WOODEN) {
            this.shovelType = ShovelType.STONE;
            this.durability = ShovelType.STONE.getDurability();
        } else if (this.shovelType == ShovelType.STONE) {
            this.shovelType = ShovelType.IRON;
            this.durability = ShovelType.IRON.getDurability();
        } else if (this.shovelType == ShovelType.IRON) {
            this.shovelType = ShovelType.GOLDEN;
            this.durability = ShovelType.GOLDEN.getDurability();
        } else if (this.shovelType == ShovelType.GOLDEN) {
            this.shovelType = ShovelType.DIAMOND;
            this.durability = ShovelType.DIAMOND.getDurability();
        } else if (this.shovelType == ShovelType.DIAMOND) {
            System.out.println("This shovel can't be upgraded more.");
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
    public String toString() {
        return this.shovelType.getMaterial() + " Shovel D" + this.durability;
    }

    @Override
    public void repair() {
        this.durability = this.shovelType.getDurability();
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
