package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.target.Target;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StunDamageStrategyTest {
    @Test
    void shouldDealDamageAndStunTarget() {
        Target enemy = new Target(100);
        Damaging stunDamage = new StunDamageStrategy(20, 1.0, 2.5);

        stunDamage.attack(enemy);

        assertEquals(80, enemy.getCurrentHealth());
        assertTrue(enemy.isStunned());
    }

}
