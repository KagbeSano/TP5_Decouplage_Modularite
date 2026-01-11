package fr.bts.iris.slam.systems;
import fr.bts.iris.slam.strategies.EnchantableDamaging;
import fr.bts.iris.slam.strategies.EnchantableHealing;
import fr.bts.iris.slam.target.Target;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DruidStaffTest {

    @Test
    void shouldAcceptTwoStrategiesInConstructor() {
        EnchantableDamaging damageStrategy = new MeleeDamageStrategy(30);
        EnchantableHealing healingStrategy = new BasicHealingStrategy(20);
        DruidStaff staff = new DruidStaff("Babaen",damageStrategy,healingStrategy);
        assertNotNull(staff);
    }

    @Test
    void shouldWorkWithAnyCombinationOfStrategies() {
        Target enemy = new Target(100);
        Target ally = new Target(100);
        ally.takeDamage(50);

        EnchantableDamaging magicDamage = new MagicDamageStrategy(30);
        EnchantableHealing regeneration = new RegenerationStrategy(20);

        DruidStaff staff = new DruidStaff("Kaba",magicDamage,regeneration);

        staff.attack(enemy);
        staff.heal(ally);

        assertEquals(70, enemy.getCurrentHealth());
        assertEquals(70, ally.getCurrentHealth());
    }

    @Test
    void shouldHaveCorrectName() {
        EnchantableDamaging damageStrategy = new MeleeDamageStrategy(10);
        EnchantableHealing healingStrategy = new BasicHealingStrategy(5);

        DruidStaff staff = new DruidStaff("Macenta",damageStrategy,healingStrategy);
        assertEquals("Macenta", staff.getName());
    }
}
