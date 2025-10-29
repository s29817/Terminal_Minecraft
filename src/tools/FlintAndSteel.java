package tools;

import entities.Entity;
import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;

public class FlintAndSteel extends Tool {
    private final static int MAX_DURABILITY = 64;
    private int durability = 64;

    public void fire(WorldMap wm, Player player) {
        WorldCell[][] worldCells = wm.getWorldMap();
        Entity entity = worldCells[player.getPosX()][player.getPosY()].getEntity();
        if (entity != null && this.use()) {
            entity.isOnFire(wm, player);
        } else if (entity == null) {
            System.out.println("There is nothing to set on fire.");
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
        return 1;
    }

    @Override
    public int getToolSpeed() {
        return 1;
    }

    @Override
    public String toString() {
        return "Flint and Steel D" + this.durability;
    }

    @Override
    public void repair() {
        this.durability = MAX_DURABILITY;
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
