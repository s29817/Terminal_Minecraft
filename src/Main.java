import blocks.*;
import entities.*;
import gameplay.Player;
import gameplay.WorldCell;
import gameplay.WorldMap;
import interfaces.Collectable;
import interfaces.Repairable;
import interfaces.Upgradable;
import items.*;
import tools.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println();
        System.out.println("\033[0;32m" + "Welcome to this console edition of Minecraft!" + "\033[0m");
        System.out.println();
        System.out.println("ver1.0 by Maciej Dawid");
        System.out.println();
        System.out.println("Ready Player One? Type:" + "\033[0;34m" + " YES" + "\033[0m" + " or " + "\033[0;31m" + "NO" + "\033[0m");
        Scanner scanner = new Scanner(System.in);
        String answer = scanner.nextLine();

        while (!answer.equalsIgnoreCase("yes")) {
            if (answer.equalsIgnoreCase("no")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Please try typing again.");
                answer = scanner.nextLine();
            }
        }

        if (answer.equalsIgnoreCase("yes")) {
            gameLoop();
        }
    }

    private static void gameLoop() {
        Player player = new Player();
        WorldMap worldMap = new WorldMap(player.getPosX(), player.getPosY());
        WorldCell[][] worldCells = worldMap.getWorldMap();
        ArrayList<Collectable> inventory = player.getInventory();
        boolean firstTime = true;
        Scanner scanner = new Scanner(System.in);

        while (true) {
            worldMap.printWorldMap();
            System.out.println("What would you like to do?");
            if (firstTime) {
                System.out.println("For commands type HELP.");
                firstTime = false;
            }
            String command = scanner.nextLine();
            if (command.equalsIgnoreCase("help")) {
                help();
            } else if (command.equalsIgnoreCase("show inventory")) {
                player.showInventory();
            } else if (command.equalsIgnoreCase("slot")) {
                System.out.println("Which inventory slot would you like to choose?");
                int slot = 0;
                try {
                    slot = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Please use numbers only.");
                }
                if (slot > 36) {
                    player.setChosenSlot(36);
                } else if (slot < 1) {
                    player.setChosenSlot(1);
                } else {
                    player.setChosenSlot(slot);
                }
            } else if (command.equalsIgnoreCase("add")) {
                add(player);
            } else if (command.equalsIgnoreCase("spawn")) {
                spawn(worldMap, player);
            } else if (command.equalsIgnoreCase("drop")) {
                try {
                    (inventory.get(player.getChosenSlot() - 1)).drop(worldMap, player);
                } catch (NullPointerException e) {
                    System.out.println("Sorry, this slot doesn't seem to be occupied.");
                }
            } else if (command.equalsIgnoreCase("upgrade")) {
                if (inventory.get(player.getChosenSlot() - 1) instanceof Upgradable) {
                    ((Upgradable) inventory.get(player.getChosenSlot() - 1)).upgrade();
                } else {
                    System.out.println("You cannot upgrade this.");
                }
            } else if (command.equalsIgnoreCase("repair")) {
                if (inventory.get(player.getChosenSlot() - 1) instanceof Repairable) {
                    ((Repairable) inventory.get(player.getChosenSlot() - 1)).repair();
                } else {
                    System.out.println("You cannot repair this.");
                }
            } else if (command.equalsIgnoreCase("quit")) {
                return;
            } else if (command.equalsIgnoreCase("place")) {
                try {
                    if (worldCells[player.getPosX()][player.getPosY()].getBlock() == null) {
                        if (inventory.get(player.getChosenSlot() - 1) instanceof Block) {
                            ((Block) inventory.get(player.getChosenSlot() - 1)).place(worldMap, player);
                        } else {
                            System.out.println("You cannot place this in the world.");
                        }
                    } else {
                        System.out.println("This spot is already occupied.");
                    }
                } catch (NullPointerException e) {
                    System.out.println("Sorry, this inventory slot doesn't seem to be occupied.");
                }
            } else if (command.equalsIgnoreCase("mine")) {
                if (worldCells[player.getPosX()][player.getPosY()].getBlock() != null) {
                    worldCells[player.getPosX()][player.getPosY()].getBlock().mine(worldMap, player);
                } else {
                    System.out.println("You tried to mine, but there's only Bedrock here.");
                }
            } else if (command.equalsIgnoreCase("collect")) {
                collect(worldMap, player);
            } else if (command.equalsIgnoreCase("check")) {
                worldCells[player.getPosX()][player.getPosY()].describe();
            } else if (command.equalsIgnoreCase("hit")) {
                if (worldCells[player.getPosX()][player.getPosY()].getEntity() != null) {
                    worldCells[player.getPosX()][player.getPosY()].getEntity().hit(worldMap, player);
                    if (worldCells[player.getPosX()][player.getPosY()].getEntity() != null) {
                        System.out.println("You've hit the poor entity. It's remaining health is " + worldCells[player.getPosX()][player.getPosY()].getEntity().getHealth());
                    } else {
                        System.out.println("You've killed the entity.");
                    }
                } else {
                    System.out.println("You tried to hit, but there's nothing here.");
                }
            } else if (command.equalsIgnoreCase("fire")) {
                if (inventory.get(player.getChosenSlot() - 1) instanceof FlintAndSteel) {
                    if (worldCells[player.getPosX()][player.getPosY()].getEntity() != null) {
                        worldCells[player.getPosX()][player.getPosY()].getEntity().isOnFire(worldMap, player);
                    } else {
                        System.out.println("There is no entity to set fire on.");
                    }
                } else {
                    System.out.println("Please use Flint and Steel instead.");
                }
            } else if (command.equalsIgnoreCase("move up")) {
                System.out.println("By how many blocks?");
                int move = 0;
                try {
                    move = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException ignored) {
                }
                if (move > 0) {
                    player.moveUp(move, worldMap);
                } else {
                    System.out.println("Please use positive integers only.");
                }
            } else if (command.equalsIgnoreCase("move down")) {
                System.out.println("By how many blocks?");
                int move = 0;
                try {
                    move = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException ignored) {
                }
                if (move > 0) {
                    player.moveDown(move, worldMap);
                } else {
                    System.out.println("Please use positive integers only.");
                }
            } else if (command.equalsIgnoreCase("move left")) {
                System.out.println("By how many blocks?");
                int move = 0;
                try {
                    move = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException ignored) {
                }
                if (move > 0) {
                    player.moveLeft(move, worldMap);
                } else {
                    System.out.println("Please use positive integers only.");
                }
            } else if (command.equalsIgnoreCase("move right")) {
                System.out.println("By how many blocks?");
                int move = 0;
                try {
                    move = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException ignored) {
                }
                if (move > 0) {
                    player.moveRight(move, worldMap);
                } else {
                    System.out.println("Please use positive integers only.");
                }
            } else {
                System.out.println("Please try typing again.");
            }
        }
    }

    private static void spawn(WorldMap worldMap, Player player) {
        WorldCell[][] worldCells = worldMap.getWorldMap();
        WorldCell cell = worldCells[player.getPosX()][player.getPosY()];
        Scanner scanner = new Scanner(System.in);
        if (cell.getEntity() == null) {
            System.out.println("What would you like to spawn?");
            String spawn = scanner.nextLine();
            if (spawn.equalsIgnoreCase("cat")) {
                cell.setEntity(new Cat());
            } else if (spawn.equalsIgnoreCase("chicken")) {
                cell.setEntity(new Chicken());
            } else if (spawn.equalsIgnoreCase("cow")) {
                cell.setEntity(new Cow());
            } else if (spawn.equalsIgnoreCase("creeper")) {
                cell.setEntity(new Creeper());
            } else if (spawn.equalsIgnoreCase("enderman")) {
                cell.setEntity(new Enderman());
            } else if (spawn.equalsIgnoreCase("pig")) {
                cell.setEntity(new Pig());
            } else if (spawn.equalsIgnoreCase("sheep")) {
                cell.setEntity(new Sheep());
            } else if (spawn.equalsIgnoreCase("skeleton")) {
                cell.setEntity(new Skeleton());
            } else if (spawn.equalsIgnoreCase("slime")) {
                cell.setEntity(new Slime());
            } else if (spawn.equalsIgnoreCase("spider")) {
                cell.setEntity(new Spider());
            } else if (spawn.equalsIgnoreCase("zombie")) {
                cell.setEntity(new Zombie());
            } else {
                System.out.println("Please try typing again.");
            }
        } else {
            System.out.println("This spot is already occupied.");
        }
    }

    private static void help() {
        System.out.println();
        System.out.println("\033[0;32m" + "List of available commands:" + "\033[0m");
        System.out.println();
        System.out.println("move up/down/left/right - Moves the player for requested amount of blocks.");
        System.out.println("check - Describes the world cell the player is currently in.");
        System.out.println("show inventory - Displays the player's inventory.");
        System.out.println("slot - Activates the chosen inventory slot.");
        System.out.println("add - Adds any of the available blocks or items.");
        System.out.println("\tAvailable blocks: Cobblestone, Dirt, Grass Block, Gravel, Log, Planks, Sand, Stone, Wool.");
        System.out.println("\tAvailable items: Bone, Ender Pearl, Feather, Gunpowder, Leather, Porkchop, Raw Beef, Raw Chicken,");
        System.out.println("\tRaw Mutton, Raw Porkchop, Rotten Flesh, Slimeball, String.");
        System.out.println("drop - Drops the content of the active inventory slot.");
        System.out.println("spawn - Spawns any of the available entities if the coordinates are free.");
        System.out.println("\tAvailable entities: Cat, Chicken, Cow, Creeper, Enderman, Pig, Sheep, Skeleton, Slime, Spider, Zombie.");
        System.out.println("upgrade - Upgrades the currently active tool by one tier.");
        System.out.println("repair - Repairs the currently active tool to full durability.");
        System.out.println("mine - Mines the block the player is currently standing on.");
        System.out.println("collect - Collects any items lying on the ground near the player.");
        System.out.println("place - Places the active block on the player's position.");
        System.out.println("hit - Hits an entity on the player's position.");
        System.out.println("fire - Sets an entity on fire on the player's position when using Flint and Steel.");
        System.out.println("quit - Quits the game.");
        System.out.println();
        System.out.println("[XY*] world map cells represent:");
        System.out.println("X - the type of block");
        System.out.println("Y - the type of entity if present");
        System.out.println("* - shows up if there are any items waiting to be collected.");
    }

    private static void add(Player player) {
        Scanner scanner = new Scanner(System.in);
        if (player.getInventory().contains(null)) {
            if (player.getInventory().get(player.getChosenSlot() - 1) == null) {
                System.out.println("What would you like to add?");
                String creative = scanner.nextLine();
                if (creative.equalsIgnoreCase("cobblestone")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Cobblestone(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("dirt")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Dirt(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("grass block")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new GrassBlock(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("gravel")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Gravel(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("log")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Log(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("planks")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Planks(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("sand")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Sand(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("stone")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Stone(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("wool")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Wool(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("bone")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Bone(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("ender pearl")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new EnderPearl(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("feather")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Feather(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("gunpowder")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Gunpowder(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("leather")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Leather(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("porkchop")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Porkchop(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("raw beef")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new RawBeef(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("raw chicken")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new RawChicken(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("raw mutton")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new RawMutton(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("raw porkchop")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new RawPorkchop(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("rotten flesh")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new RottenFlesh(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("slimeball")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new Slimeball(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("string")) {
                    System.out.println("How many?");
                    int number = 0;
                    try {
                        number = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException ignored) {
                    }
                    if (number > 0) {
                        player.getInventory().set(player.getChosenSlot() - 1, new StringItem(number));
                    } else {
                        System.out.println("Please use positive integers only.");
                    }
                } else if (creative.equalsIgnoreCase("Axe")) {
                    player.getInventory().set(player.getChosenSlot() - 1, new Axe());
                } else if (creative.equalsIgnoreCase("Flint and Steel")) {
                    player.getInventory().set(player.getChosenSlot() - 1, new FlintAndSteel());
                } else if (creative.equalsIgnoreCase("Hoe")) {
                    player.getInventory().set(player.getChosenSlot() - 1, new Hoe());
                } else if (creative.equalsIgnoreCase("Pickaxe")) {
                    player.getInventory().set(player.getChosenSlot() - 1, new Pickaxe());
                } else if (creative.equalsIgnoreCase("Shovel")) {
                    player.getInventory().set(player.getChosenSlot() - 1, new Shovel());
                } else if (creative.equalsIgnoreCase("Sword")) {
                    player.getInventory().set(player.getChosenSlot() - 1, new Sword());
                } else {
                    System.out.println("Please try typing again.");
                }
            } else {
                System.out.println("Sorry, this slot is not available.");
            }
        } else {
            System.out.println("Sorry, it seems your inventory is full.");
        }
    }

    public static void collect(WorldMap wm, Player player) {
        WorldCell[][] worldCell = wm.getWorldMap();
        ArrayList<Collectable> collectables = worldCell[player.getPosX()][player.getPosY()].getItems();

        if (!collectables.isEmpty()) {
            for (int i = collectables.size() - 1; i >= 0; i--) {
                collectables.get(i).collect(wm, player);
            }
        } else {
            System.out.println("There is nothing to collect here.");
        }
    }
}