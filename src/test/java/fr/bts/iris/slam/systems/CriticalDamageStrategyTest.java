package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Damaging;
import org.junit.jupiter.api.Test;
import fr.bts.iris.slam.target.Target;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CriticalDamageStrategyTest {
    @Test
    void shouldDealCriticalDamage() {
        Target enemy = new Target(100);
        Damaging critDamage = new CriticalDamageStrategy(30, 1.0);

        critDamage.attack(enemy);

        assertEquals(40, enemy.getCurrentHealth());
    }

}
