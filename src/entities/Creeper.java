package entities;

import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Collectable;
import items.Gunpowder;
import tools.Tool;

public class Creeper extends Entity {
    private static final String CODE = "C";
    private static final String NAME = "Creeper";
    private int healthPoints = 20;
    private boolean isOnFire = false;

//drops gunpowder 0-2

    @Override
    public void hit(WorldMap wm, Player player) {
        Collectable tool = player.getInventory().get(player.getChosenSlot() - 1);
        if (tool instanceof Tool && ((Tool) tool).use()) {
            this.healthPoints = (int) (this.healthPoints - ((Tool) tool).getAttackDamage());
        } else if (!(tool instanceof Tool)) {
            this.healthPoints--;
        }
        if (this.healthPoints <= 0) kill(wm, player);
    }

    @Override
    public void kill(WorldMap wm, Player player) {
        WorldCell[][] worldCells = wm.getWorldMap();
        for (int i = 1; i < (Math.random() * 3); i++) {
            worldCells[player.getPosX()][player.getPosY()].addItem(new Gunpowder());
        }
        worldCells[player.getPosX()][player.getPosY()].setEntity(null);
    }

    @Override
    public void isOnFire(WorldMap wm, Player player) {
        Runnable fireDamage = () -> {
            this.isOnFire = true;
            while (this.healthPoints > 0) {
                this.healthPoints--;
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            kill(wm, player);
            this.isOnFire = false;
        };

        Thread thread = new Thread(fireDamage);
        thread.start();
    }

    @Override
    public void getStatus() {
        System.out.println("There is a " + NAME + " with " + this.healthPoints + " health points.");
        if (this.isOnFire) {
            System.out.println("This entity is also on fire.");
        }
    }

    public String getName() {
        return NAME;
    }

    public String getCode() {
        return "\033[0;32m" + CODE + "\033[0m";
    }

    public int getHealth() {
        return this.healthPoints;
    }
}
