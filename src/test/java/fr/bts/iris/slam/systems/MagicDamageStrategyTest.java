package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.target.Target;
import org.junit.jupiter.api.Test;
import  static  org.junit.jupiter.api.Assertions.assertEquals;
public class MagicDamageStrategyTest {
    @Test
    void getDamage_returns_base_damage()
    {
        Damaging strategy = new MagicDamageStrategy(10);
        assertEquals(10,strategy.getDamage());
    }
    @Test
    void attack_returns_magic_damage() {
        Target target = new Target(100);
        Damaging strategy = new MagicDamageStrategy(10);
        strategy.attack(target);
        assertEquals(15, target.getCurrentHealth());
    }

}
