package fr.bts.iris.slam.systems;
import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.strategies.EnchantableDamaging;
import fr.bts.iris.slam.target.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class SwordTest
{
        private Sword sword;
        private Target enemy;

        @BeforeEach
        void setUp() {
            // Partie 1 : Sword crée son CombatSystem en interne
            // Sword reçoit maintenant sa stratégie (injection de dépendance)
            EnchantableDamaging strategy = new MeleeDamageStrategy(50);
            sword = new Sword("Iron Blade",strategy );
            enemy = new Target(100);
        }

        @Test
        void shouldAttackTarget() {
            sword.attack(enemy);
            assertEquals(50, enemy.getCurrentHealth());
        }

        @Test
        void shouldReturnCorrectDamage() {
            assertEquals(50, sword.getDamage());
        }

        @Test
        void shouldHaveCorrectName() {
            assertEquals("Iron Blade", sword.getName());
        }

        // TODO Partie 2 : Ajouter les tests pour l'injection de dépendances


    @Test
    void sword_accepts_strategy_via_constructor() {
        Sword sword = new Sword("Test Sword", new MeleeDamageStrategy(10));
        assertNotNull(sword);
    }

    @Test
    void same_sword_works_with_different_strategies() {
        Target target = new Target(100);

        Sword meleeSword = new Sword("Sano", new MeleeDamageStrategy(10));
        meleeSword.attack(target);
        assertEquals(90, target.getCurrentHealth());

        Sword magicSword = new Sword("Sow", new MagicDamageStrategy(10));
        magicSword.attack(target);
        assertEquals(75, target.getCurrentHealth());
    }



}
