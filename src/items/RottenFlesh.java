package items;

import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Collectable;
import interfaces.Stackable;

import java.util.ArrayList;

public class RottenFlesh extends Item implements Stackable {
    private static final String NAME = "Rotten Flesh";
    private int inStack;

    public RottenFlesh() {
        this.inStack = 1;
    }

    public RottenFlesh(int inStack) {
        if (inStack > 64) {
            this.inStack = 64;
        } else {
            this.inStack = inStack;
        }
    }

    @Override
    public int count() {
        return this.inStack;
    }

    @Override
    public void addToStack() {
        this.inStack++;
    }

    @Override
    public void removeFromStack() {
        this.inStack--;
    }

    @Override
    public String toString() {
        return NAME + " " + this.inStack;
    }

    @Override
    public void collect(WorldMap wm, Player player) {
        WorldCell[][] worldMap = wm.getWorldMap();
        WorldCell cell = worldMap[player.getPosX()][player.getPosY()];
        ArrayList<Collectable> inventory = player.getInventory();

        for (Collectable collectable : inventory) {
            if (collectable instanceof RottenFlesh) {
                if (((RottenFlesh) collectable).count() < 64) {
                    for (int i = 0; (i < (64 - ((RottenFlesh) collectable).count()) && (this.count() > 0)); i++) {
                        ((RottenFlesh) collectable).addToStack();
                        this.removeFromStack();
                    }
                }
            }
        }
        if (this.count() == 0) {
            cell.removeItem(this);
        } else if ((this.count() > 0) && inventory.contains(null)) {
            player.addToInventory(this);
            cell.removeItem(this);
        }
    }

    @Override
    public void drop(WorldMap wm, Player player) {
        WorldCell[][] worldMap = wm.getWorldMap();
        worldMap[player.getPosX()][player.getPosY()].addItem(this);
        player.removeFromInventory(this);
    }
}
