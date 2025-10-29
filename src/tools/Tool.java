package tools;

import interfaces.Collectable;
import interfaces.Repairable;

public abstract class Tool implements Repairable, Collectable {

    public abstract boolean use();

    public abstract double getAttackDamage();

    public abstract int getToolSpeed();

    public abstract String toString();
}
