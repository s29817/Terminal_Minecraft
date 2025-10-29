package tools;

public enum SwordType {

    WOODEN("Wooden", 59, 2, 4),
    STONE("Stone", 131, 4, 5),
    IRON("Iron", 250, 6, 6),
    GOLDEN("Golden", 32, 12, 4),
    DIAMOND("Diamond", 1561, 8, 7);

    private final int durability, toolSpeed, attackDamage;
    private final String material;

    SwordType(String material, int durability, int toolSpeed, int attackDamage) {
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
