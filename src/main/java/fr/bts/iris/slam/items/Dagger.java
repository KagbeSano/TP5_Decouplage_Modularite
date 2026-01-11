package fr.bts.iris.slam.items;

import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.target.Target;

public class Dagger extends Item implements Damaging
{
    private final Damaging strategy;

    public Dagger(String name, Damaging strategy ){
        super(name);
        if (strategy == null) {
            throw new IllegalArgumentException("Damage strategy cannot be null");
        }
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
