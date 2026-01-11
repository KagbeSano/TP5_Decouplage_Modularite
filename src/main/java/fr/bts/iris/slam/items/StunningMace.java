package fr.bts.iris.slam.items;

import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.target.Target;

public class StunningMace extends Item implements Damaging
{
    private final Damaging strategy;

    public StunningMace(String name, Damaging strategy) {
        super(name);
        this.strategy = strategy;
    }

    @Override
    public void attack(Target target) {
        strategy.attack(target);
    }

    @Override
    public int getDamage() {
        return strategy.getDamage();
    }
}

