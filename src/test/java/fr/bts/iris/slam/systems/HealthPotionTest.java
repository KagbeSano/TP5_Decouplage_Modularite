package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.target.Target;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HealthPotionTest {

    @Test
    void shouldHealTarget()
    {
        Target target = new Target(200);
        target.takeDamage(100);
        HealthPotion potion = new HealthPotion("Health Potion", 30);

        potion.heal(target);

        assertEquals(130, target.getCurrentHealth());
    }

    @Test
    void shouldReturnCorrectHealAmount() {
        HealthPotion potion = new HealthPotion("Health Potion", 25);

        assertEquals(25, potion.getHealPower());
    }

    @Test
    void shouldHaveCorrectName() {
        HealthPotion potion = new HealthPotion("Health Potion", 20);

        assertEquals("Health Potion", potion.getName());
    }

    @Test
    void shouldRejectNegativeHeal() {
        assertThrows(IllegalArgumentException.class,
                () -> new HealthPotion("Bad Potion", -10));
    }
}
