package fr.bts.iris.slam.systems;
import  fr.bts.iris.slam.target.Target;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class HealingSystemTest
{


    @Test
    void shouldHealTarget() {
        Target target = new Target(50);
        HealingSystem healingSystem = new HealingSystem(30);

        healingSystem.heal(target);

        assertEquals(80, target.getCurrentHealth());
    }

    @Test
    void shouldReturnHealAmount() {
        HealingSystem healingSystem = new HealingSystem(25);

        assertEquals(25, healingSystem.getHealAmount());
    }

    @Test
    void shouldRejectNegativeHealAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> new HealingSystem(-10));
    }
}
