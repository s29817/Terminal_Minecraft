package interfaces;

import gameplay.Player;
import gameplay.WorldMap;

public interface Collectable {

    void collect(WorldMap wm, Player player);

    void drop(WorldMap wm, Player player);
}
