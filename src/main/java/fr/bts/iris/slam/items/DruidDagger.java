package fr.bts.iris.slam.items;

import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.capabilities.Healing;
import fr.bts.iris.slam.target.Target;

public class DruidDagger implements Damaging, Healing
{
    private final Damaging damaging;
    private final Healing healing;

    public DruidDagger(Damaging damaging, Healing healing) {
        this.damaging = damaging;
        this.healing = healing;
    }

    @Override
    public void attack(Target target) {
        damaging.attack(target);
    }

    @Override
    public int getDamage() {
        return damaging.getDamage();
    }

    @Override
    public void heal(Target target) {
        healing.heal(target);
    }

    @Override
    public int getHealPower() {
        return healing.getHealPower();
    }
}

