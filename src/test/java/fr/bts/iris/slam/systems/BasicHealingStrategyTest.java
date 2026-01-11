package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Healing;
import org.junit.jupiter.api.Test;
import  fr.bts.iris.slam.target.Target;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BasicHealingStrategyTest
{
    @Test
    void should_heal_like_old_healing_system() {
        Target target = new Target(100);
        target.takeDamage(40); // PV = 60

        Healing healing = new BasicHealingStrategy(20);
        healing.heal(target);

        assertEquals(80, target.getCurrentHealth());
    }

}
