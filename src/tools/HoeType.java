package tools;

public enum HoeType {

    WOODEN("Wooden", 59, 2, 1),
    STONE("Stone", 131, 4, 1),
    IRON("Iron", 250, 6, 1),
    GOLDEN("Golden", 32, 12, 1),
    DIAMOND("Diamond", 1561, 8, 1);

    private final int durability, toolSpeed, attackDamage;
    private final String material;

    HoeType(String material, int durability, int toolSpeed, int attackDamage) {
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
