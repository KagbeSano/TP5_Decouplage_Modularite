package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.capabilities.Enchantable;
import fr.bts.iris.slam.strategies.EnchantableDamaging;
import fr.bts.iris.slam.target.Target;

public class MeleeDamageStrategy implements Damaging, EnchantableDamaging {

    private final int baseDamage;

    public MeleeDamageStrategy(int baseDamage) {

        this.baseDamage = baseDamage;
    }

    @Override
    public void attack(Target target) {
        attack(target, null);
    }

    @Override
    public int getDamage() {
        return baseDamage;
    }

    @Override
    public void attack(Target target, Enchantable enchantments) {
        int damage = getDamage(enchantments);
        target.takeDamage(damage);
    }

    @Override
    public int getDamage(Enchantable enchantments) {
        if (enchantments != null) {
            return enchantments.modifyValue(baseDamage);
        }
        return baseDamage;
    }
}
