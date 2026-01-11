package fr.bts.iris.slam.strategies;

import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.capabilities.Enchantable;
import fr.bts.iris.slam.target.Target;

public interface EnchantableDamaging extends Damaging {
    @Override
    void attack(Target target);

    @Override
    int getDamage();

    void attack(Target target, Enchantable enchantments);  // Surcharge
    int getDamage(Enchantable enchantments);// Surcharge
}
