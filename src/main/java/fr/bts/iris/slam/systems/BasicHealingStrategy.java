package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.strategies.EnchantableHealing;
import fr.bts.iris.slam.capabilities.Enchantable;
import fr.bts.iris.slam.target.Target;

public class BasicHealingStrategy implements EnchantableHealing {

    private final int healPower;

    public BasicHealingStrategy(int healPower) {
        if (healPower < 0) {
            throw new IllegalArgumentException("Soin négatif interdit");
        }
        this.healPower = healPower;
    }
    @Override
    public void heal(Target target) {
        heal(target, null);
    }

    @Override
    public int getHealPower() {
        return getHealPower(null);
    }
    @Override
    public void heal(Target target, Enchantable enchantments) {
        int heal = getHealPower(enchantments);
        target.heal(heal);
    }

    @Override
    public int getHealPower(Enchantable enchantments) {
        int heal = healPower;

        if (enchantments != null) {
            heal = enchantments.modifyValue(heal);
        }

        return heal;
    }
}
