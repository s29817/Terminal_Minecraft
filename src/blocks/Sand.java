package blocks;

import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Collectable;
import interfaces.Stackable;
import tools.Shovel;
import tools.Tool;

import java.util.ArrayList;

public class Sand extends Block implements Stackable {
    private static final String CODE = "S";
    private static final String NAME = "Sand";
    private final double HARDNESS = 0.5;
    private int inStack;

    public Sand() {
        this.inStack = 1;
    }

    public Sand(int inStack) {
        if (inStack > 64) {
            this.inStack = 64;
        } else {
            this.inStack = inStack;
        }
    }

    @Override
    public void place(WorldMap wm, Player player) {
        WorldCell[][] worldMap = wm.getWorldMap();
        if (inStack > 1) {
            if (worldMap[player.getPosX()][player.getPosY()].getBlock() == null) {
                worldMap[player.getPosX()][player.getPosY()].setBlock(new Sand());
                this.removeFromStack();
            } else {
                System.out.println("This coordinates are already taken");
            }
        } else {
            if (worldMap[player.getPosX()][player.getPosY()].getBlock() == null) {
                worldMap[player.getPosX()][player.getPosY()].setBlock(this);
                player.removeFromInventory(this);
            } else {
                System.out.println("This coordinates are already taken");
            }
        }
    }

    @Override
    public void mine(WorldMap wm, Player player) {
//quicker for shovel
        WorldCell[][] worldMap = wm.getWorldMap();
        ArrayList<Collectable> inventory = player.getInventory();
        Collectable tool = inventory.get(player.getChosenSlot() - 1);
        if (tool instanceof Shovel) {
            if (((Shovel) tool).use()) {
                double timeToMine = HARDNESS * 1.5 / ((Shovel) tool).getToolSpeed();
                System.out.println("Mining...");
                try {
                    Thread.sleep((long) (timeToMine * 1000));
                } catch (InterruptedException e) {
                    System.out.println("Couldn't mine!");
                }
                System.out.println("Done!");
                worldMap[player.getPosX()][player.getPosY()].setBlock(null);
                worldMap[player.getPosX()][player.getPosY()].addItem(this);
            }
        } else if (tool instanceof Tool) {
            if (((Tool) tool).use()) {
                double timeToMine = HARDNESS * 5 / ((Tool) tool).getToolSpeed();
                System.out.println("Mining...");
                try {
                    Thread.sleep((long) (timeToMine * 1000));
                } catch (InterruptedException e) {
                    System.out.println("Couldn't mine!");
                }
                System.out.println("Done!");
                worldMap[player.getPosX()][player.getPosY()].setBlock(null);
                worldMap[player.getPosX()][player.getPosY()].addItem(this);
            }
        } else {
            double timeToMine = HARDNESS * 5;
            System.out.println("Mining...");
            try {
                Thread.sleep((long) (timeToMine * 1000));
            } catch (InterruptedException e) {
                System.out.println("Couldn't mine!");
            }
            System.out.println("Done!");
            worldMap[player.getPosX()][player.getPosY()].setBlock(null);
            worldMap[player.getPosX()][player.getPosY()].addItem(this);
        }
    }

    @Override
    public void collect(WorldMap wm, Player player) {
        WorldCell[][] worldMap = wm.getWorldMap();
        WorldCell cell = worldMap[player.getPosX()][player.getPosY()];
        ArrayList<Collectable> inventory = player.getInventory();

        for (Collectable collectable : inventory) {
            if (collectable instanceof Sand) {
                if (((Sand) collectable).count() < 64) {
                    for (int i = 0; (i < (64 - ((Sand) collectable).count()) && (this.count() > 0)); i++) {
                        ((Sand) collectable).addToStack();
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

    public String getCode() {
        return "\033[0;33m" + CODE + "\033[0m";
    }

    public String getName() {
        return NAME;
    }

    public String toString() {
        return NAME + " " + this.inStack;
    }

    @Override
    public int count() {
        return inStack;
    }

    @Override
    public void addToStack() {
        inStack++;
    }

    @Override
    public void removeFromStack() {
        inStack--;
    }
}
