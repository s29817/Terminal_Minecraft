package tools;

public enum PickaxeType {

    WOODEN("Wooden", 59, 2, 2),
    STONE("Stone", 131, 4, 3),
    IRON("Iron", 250, 6, 4),
    GOLDEN("Golden", 32, 12, 2),
    DIAMOND("Diamond", 1561, 8, 5);

    private final int durability, toolSpeed, attackDamage;
    private final String material;

    PickaxeType(String material, int durability, int toolSpeed, int attackDamage) {
        this.material = material;
        this.durability = durability;
        this.toolSpeed = toolSpeed;
        this.attackDamage = attackDamage;
    }

    public String getMaterial() {
        return material;
    }

    public int getDurability() {
        return durability;
    }

    public int getToolSpeed() {
        return toolSpeed;
    }

    public int getDamage() {
        return attackDamage;
    }
}
