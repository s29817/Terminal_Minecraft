package entities;

import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Collectable;
import items.Leather;
import items.RawBeef;
import tools.Tool;

public class Cow extends Entity {
    private static final String CODE = "C";
    private static final String NAME = "Cow";
    private int healthPoints = 10;
    private boolean isOnFire = false;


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
//drops raw beef 1-3; leather 0-2
        WorldCell[][] worldCells = wm.getWorldMap();
        for (int i = 0; i < (Math.random() * 3); i++) {
            worldCells[player.getPosX()][player.getPosY()].addItem(new RawBeef());
        }
        for (int i = 1; i < (Math.random() * 3); i++) {
            worldCells[player.getPosX()][player.getPosY()].addItem(new Leather());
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

    public String getCode() {
        return CODE;
    }

    public String getName() {
        return NAME;
    }

    public int getHealth() {
        return this.healthPoints;
    }
}
