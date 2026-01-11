package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.target.Target;

import java.util.Random;

public class StunDamageStrategy implements Damaging
{
    private final int damage;
    private final double stunChance;
    private final double stunDuration;
    private final Random random = new Random();

    public StunDamageStrategy(int damage, double stunChance, double stunDuration) {
        this.damage = damage;
        this.stunChance = stunChance;
        this.stunDuration = stunDuration;
    }

    @Override
    public void attack(Target target) {
        target.takeDamage(damage);

        if (random.nextDouble() <= stunChance) {
            target.applyStun(stunDuration);
        }
    }

    @Override
    public int getDamage() {
        return damage;
    }
}
