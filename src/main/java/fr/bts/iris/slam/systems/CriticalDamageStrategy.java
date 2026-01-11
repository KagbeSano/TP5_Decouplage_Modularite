package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.strategies.EnchantableDamaging;
import fr.bts.iris.slam.capabilities.Enchantable;
import fr.bts.iris.slam.target.Target;

import java.util.Random;

public class CriticalDamageStrategy implements EnchantableDamaging {

    private final int baseDamage;
    private final double critChance;
    private final Random random = new Random();

    public CriticalDamageStrategy(int baseDamage, double critChance) {
        if (baseDamage < 0 || critChance < 0 || critChance > 1) {
            throw new IllegalArgumentException();
        }
        this.baseDamage = baseDamage;
        this.critChance = critChance;
    }
    @Override
    public void attack(Target target) {
        attack(target, null);
    }

    @Override
    public int getDamage() {
        return getDamage(null);
    }
    @Override
    public void attack(Target target, Enchantable enchantments) {
        int damage = getDamage(enchantments);
        target.takeDamage(damage);
    }

    @Override
    public int getDamage(Enchantable enchantments) {
        int damage = baseDamage;
        if (random.nextDouble() < critChance) {
            damage *= 2;
        }
        if (enchantments != null) {
            damage = enchantments.modifyValue(damage);
        }

        return damage;
    }
}
