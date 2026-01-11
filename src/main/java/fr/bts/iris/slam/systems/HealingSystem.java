package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.target.Target;

public class HealingSystem
{
    private final int healAmount;

    public HealingSystem(int healAmount) {
        if (healAmount < 0) {
            throw new IllegalArgumentException("Soin négatif interdit");
        }
        this.healAmount = healAmount;
    }

    public int getHealAmount() {
        return healAmount;
    }

    public void heal(Target target) {
        target.heal(healAmount);
    }
}
