package tools;

import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Upgradable;

public class Sword extends Tool implements Upgradable {
    private SwordType swordType;
    private int durability;

    public Sword() {
        this.swordType = SwordType.WOODEN;
        this.durability = SwordType.WOODEN.getDurability();
    }

    public Sword(SwordType swordType) {
        this.swordType = swordType;
        this.durability = swordType.getDurability();
    }

    @Override
    public void repair() {
        this.durability = this.swordType.getDurability();
    }

    @Override
    public void upgrade() {
        if (this.swordType == SwordType.WOODEN) {
            this.swordType = SwordType.STONE;
            this.durability = SwordType.STONE.getDurability();
        } else if (this.swordType == SwordType.STONE) {
            this.swordType = SwordType.IRON;
            this.durability = SwordType.IRON.getDurability();
        } else if (this.swordType == SwordType.IRON) {
            this.swordType = SwordType.GOLDEN;
            this.durability = SwordType.GOLDEN.getDurability();
        } else if (this.swordType == SwordType.GOLDEN) {
            this.swordType = SwordType.DIAMOND;
            this.durability = SwordType.DIAMOND.getDurability();
        } else if (this.swordType == SwordType.DIAMOND) {
            System.out.println("This sword can't be upgraded more.");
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
        return this.swordType.getDamage();
    }

    @Override
    public int getToolSpeed() {
        return this.swordType.getToolSpeed();
    }

    @Override
    public String toString() {
        return this.swordType.getMaterial() + " Sword D" + this.durability;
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
