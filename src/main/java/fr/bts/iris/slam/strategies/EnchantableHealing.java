package fr.bts.iris.slam.strategies;

import fr.bts.iris.slam.capabilities.Enchantable;
import fr.bts.iris.slam.capabilities.Healing;
import fr.bts.iris.slam.target.Target;

public interface EnchantableHealing extends Healing {
    void heal(Target target, Enchantable enchantments);  // Surcharge
    int getHealPower(Enchantable enchantments);  // Surcharge
}
