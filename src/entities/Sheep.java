package entities;

import blocks.Wool;
import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Collectable;
import items.RawMutton;
import tools.Tool;

public class Sheep extends Entity {
    private static final String code = "S";
    private static final String name = "Sheep";
    private int healthPoints = 8;
    private boolean isOnFire = false;
//drops Wool 1, Raw Mutton 1-2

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
        worldCells[player.getPosX()][player.getPosY()].addItem(new Wool());
        for (int i = 0; i < (Math.random() * 3); i++) {
            worldCells[player.getPosX()][player.getPosY()].addItem(new RawMutton());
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
        System.out.println("There is a " + name + " with " + this.healthPoints + " health points.");
        if (this.isOnFire) {
            System.out.println("This entity is also on fire.");
        }
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public int getHealth() {
        return this.healthPoints;
    }
}
