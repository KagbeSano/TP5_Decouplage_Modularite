package fr.bts.iris.slam.systems;
import fr.bts.iris.slam.capabilities.Damaging;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import  fr.bts.iris.slam.target.Target;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MeleeDamageStrategyTest {

    private Damaging strategy;
    private Target target;

    @BeforeEach
    void setUp() {
        strategy = new MeleeDamageStrategy(30);
        target = new Target(100);
    }

    @Test
    void shouldAttackTarget() {
        strategy.attack(target);
        assertEquals(70, target.getCurrentHealth());
    }

    @Test
    void shouldReturnCorrectDamage() {
        assertEquals(30, strategy.getDamage());
    }
}

