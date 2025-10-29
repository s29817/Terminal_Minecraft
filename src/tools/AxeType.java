package tools;

public enum AxeType {

    WOODEN("Wooden", 59, 2, 7),
    STONE("Stone", 131, 4, 9),
    IRON("Iron", 250, 6, 9),
    GOLDEN("Golden", 32, 12, 7),
    DIAMOND("Diamond", 1561, 8, 9);

    private final int durability, toolSpeed, attackDamage;
    private final String material;

    AxeType(String material, int durability, int toolSpeed, int attackDamage) {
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
