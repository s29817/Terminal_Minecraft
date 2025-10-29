package tools;

public enum ShovelType {
    WOODEN("Wooden", 59, 2, 2.5),
    STONE("Stone", 131, 4, 3.5),
    IRON("Iron", 250, 6, 4.5),
    GOLDEN("Golden", 32, 12, 2.5),
    DIAMOND("Diamond", 1561, 8, 5.5);

    private final int durability, toolSpeed;
    private final double attackDamage;
    private final String material;

    ShovelType(String material, int durability, int toolSpeed, double attackDamage) {
        this.material = material;
        this.durability = durability;
        this.toolSpeed = toolSpeed;
        this.attackDamage = attackDamage;
    }

    public int getDurability() {
        return durability;
    }

    public int getToolSpeed() {
        return toolSpeed;
    }

    public double getDamage() {
        return attackDamage;
    }

    public String getMaterial() {
        return material;
    }
}
