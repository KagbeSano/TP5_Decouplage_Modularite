package fr.bts.iris.slam.systems;
import fr.bts.iris.slam.target.Target;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PoisonPotionTest {
    @Test
    void shouldDamageTarget() {
        Target target = new Target(100);
        PoisonPotion potion = new PoisonPotion("Poison Potion", 40);

        potion.attack(target);

        assertEquals(60, target.getCurrentHealth());
    }

    @Test
    void shouldReturnCorrectDamage() {
        PoisonPotion potion = new PoisonPotion("Poison Potion", 40);

        assertEquals(40, potion.getDamage());
    }

    @Test
    void shouldHaveCorrectName() {
        PoisonPotion potion = new PoisonPotion("Poison Potion", 40);

        assertEquals("Poison Potion", potion.getName());
    }

    @Test
    void shouldRejectNegativeDamage() {
        assertThrows(IllegalArgumentException.class,
                () -> new PoisonPotion("Bad Poison", -10));
    }
}

