package blocks;

import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Collectable;
import interfaces.Stackable;
import tools.Pickaxe;
import tools.Tool;

import java.util.ArrayList;

public class Stone extends Block implements Stackable {
    private static final String CODE = "S";
    private static final String NAME = "Stone";
    private final double HARDNESS = 1.5;
    private int inStack;

    public Stone() {
        this.inStack = 1;
    }

    public Stone(int inStack) {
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
                worldMap[player.getPosX()][player.getPosY()].setBlock(new Stone());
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
//quicker for Pickaxe
        WorldCell[][] worldMap = wm.getWorldMap();
        ArrayList<Collectable> inventory = player.getInventory();
        Collectable tool = inventory.get(player.getChosenSlot() - 1);
        if (tool instanceof Pickaxe) {
            if (((Pickaxe) tool).use()) {
                double timeToMine = HARDNESS * 1.5 / ((Pickaxe) tool).getToolSpeed();
                System.out.println("Mining...");
                try {
                    Thread.sleep((long) (timeToMine * 1000));
                } catch (InterruptedException e) {
                    System.out.println("Couldn't mine!");
                }
                System.out.println("Done!");
                worldMap[player.getPosX()][player.getPosY()].setBlock(null);
                worldMap[player.getPosX()][player.getPosY()].addItem(new Cobblestone());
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
                worldMap[player.getPosX()][player.getPosY()].addItem(new Cobblestone());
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
            worldMap[player.getPosX()][player.getPosY()].addItem(new Cobblestone());
        }
    }

    @Override
    public void collect(WorldMap wm, Player player) {
        WorldCell[][] worldMap = wm.getWorldMap();
        WorldCell cell = worldMap[player.getPosX()][player.getPosY()];
        ArrayList<Collectable> inventory = player.getInventory();

        for (Collectable collectable : inventory) {
            if (collectable instanceof Stone) {
                if (((Stone) collectable).count() < 64) {
                    for (int i = 0; (i < (64 - ((Stone) collectable).count()) && (this.count() > 0)); i++) {
                        ((Stone) collectable).addToStack();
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
        return CODE;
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
