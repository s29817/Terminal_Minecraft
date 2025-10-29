package blocks;

import gameplay.Player;
import gameplay.WorldMap;
import interfaces.Collectable;

public abstract class Block implements Collectable {

    public abstract void place(WorldMap wm, Player player);

    public abstract void mine(WorldMap wm, Player player);

    public abstract void collect(WorldMap wm, Player player);

    public abstract String getCode();

    public abstract String getName();


}
