package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Healing;
import fr.bts.iris.slam.target.Target;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegenerationStrategyTest
{
    @Test
    void should_heal_progressively() {
        Target target = new Target(100);
        target.takeDamage(50); // PV = 50

        Healing regen = new RegenerationStrategy(10);
        regen.heal(target);
        regen.heal(target);

        assertEquals(70, target.getCurrentHealth());
    }

}
