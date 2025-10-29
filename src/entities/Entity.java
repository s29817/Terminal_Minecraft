package entities;

import gameplay.Player;
import gameplay.WorldMap;

public abstract class Entity {

    public abstract void hit(WorldMap wm, Player player);

    public abstract void kill(WorldMap wm, Player player);

    public abstract void isOnFire(WorldMap wm, Player player);

    public abstract void getStatus();

    public abstract String getCode();

    public abstract int getHealth();
}
