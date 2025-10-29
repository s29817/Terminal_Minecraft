package gameplay;

import interfaces.Collectable;
import tools.Pickaxe;
import tools.PickaxeType;

import java.util.ArrayList;

public class Player {
    private final ArrayList<Collectable> inventory = new ArrayList<>(36);
    private int chosenSlot = 1;
    private int posX = 7;
    private int posY = 7;

    public Player() {
        for (int i = 0; i < 36; i++) {
            this.inventory.add(null);
        }
        this.inventory.set(0, new Pickaxe(PickaxeType.DIAMOND));
    }

    public void moveRight(int i, WorldMap wm) {
        WorldCell[][] worldCells = wm.getWorldMap();
        worldCells[this.posX][this.posY].setPlayerPresent(false);

        if (15 > this.posY + i) {
            this.posY += i;
        } else {
            this.posY = 15;
        }

        worldCells[this.posX][this.posY].setPlayerPresent(true);
    }

    public void moveLeft(int i, WorldMap wm) {
        WorldCell[][] worldCells = wm.getWorldMap();
        worldCells[this.posX][this.posY].setPlayerPresent(false);


        if (0 < this.posY - i) {
            this.posY -= i;
        } else {
            this.posY = 0;
        }

        worldCells[this.posX][this.posY].setPlayerPresent(true);
    }

    public void moveUp(int i, WorldMap wm) {
        WorldCell[][] worldCells = wm.getWorldMap();
        worldCells[this.posX][this.posY].setPlayerPresent(false);

        if (0 < this.posX - i) {
            this.posX -= i;
        } else {
            this.posX = 0;
        }

        worldCells[this.posX][this.posY].setPlayerPresent(true);
    }

    public void moveDown(int i, WorldMap wm) {
        WorldCell[][] worldCells = wm.getWorldMap();
        worldCells[this.posX][this.posY].setPlayerPresent(false);

        if (15 > this.posX + i) {
            this.posX += i;
        } else {
            this.posX = 15;
        }

        worldCells[this.posX][this.posY].setPlayerPresent(true);
    }

    public void showInventory() {
        int counter = 1;
        System.out.println();
        for (int i = 0; i < this.inventory.size(); i++) {
            System.out.print((i + 1 == chosenSlot ? "\033[0;31m" + "[" + "\033[0m" : "[") + counter++ + ": " + (this.inventory.get(i) == null ? "\t" : this.inventory.get(i).toString()) + (i + 1 == chosenSlot ? "\033[0;31m" + "] " + "\033[0m" : "] "));
            if (counter % 9 == 1) {
                System.out.println();
            }
        }
        System.out.println();
    }

    public ArrayList<Collectable> getInventory() {
        return this.inventory;
    }

    public void addToInventory(Collectable o) {
        if (this.inventory.contains(null)) {
            this.inventory.set(this.inventory.indexOf(null), o);
        } else {
            System.out.println("Not enough space in inventory!");
        }
    }

    public void removeFromInventory(int index) {
        if (this.inventory.get(index) != null) {
            this.inventory.set(index, null);
        } else {
            System.out.println("This slot in inventory is empty.");
        }
    }

    public void removeFromInventory(Collectable o) {
        try {
            this.inventory.set(this.inventory.indexOf(o), null);
        } catch (Exception e) {
            System.out.println("This is no such object in inventory!");
        }
    }

    public int getChosenSlot() {
        return this.chosenSlot;
    }

    public void setChosenSlot(int chosenSlot) {
        this.chosenSlot = chosenSlot;
    }

    public int getPosX() {
        return this.posX;
    }

    public int getPosY() {
        return this.posY;
    }
}
