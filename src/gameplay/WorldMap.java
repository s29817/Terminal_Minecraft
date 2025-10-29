package gameplay;

public class WorldMap {
    private final WorldCell[][] worldMap;

    public WorldMap(int posX, int posY) {
        this.worldMap = new WorldCell[16][16];
        for (int x = 0; x < 16; x++) {
            for (int y = 0; y < 16; y++) {
                this.worldMap[x][y] = new WorldCell();
                if (x == posX && y == posY) {
                    this.worldMap[x][y].setPlayerPresent(true);
                }
            }
        }
    }

    public void printWorldMap() {
        System.out.println();
        for (int x = 0; x < 16; x++) {
            for (int y = 0; y < 16; y++) {
                System.out.print((this.worldMap[x][y].isPlayerPresent() ? "\033[0;31m" + "[" + "\033[0m" : "[") + this.worldMap[x][y].toString() + (this.worldMap[x][y].isPlayerPresent() ? "\033[0;31m" + "] " + "\033[0m" : "] "));
            }
            System.out.println();
        }
    }

    public WorldCell[][] getWorldMap() {
        return this.worldMap;
    }
}
