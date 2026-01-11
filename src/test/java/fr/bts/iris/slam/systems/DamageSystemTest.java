package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.target.Target;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DamageSystemTest
{
    @Test
  void shouldHealthDecrease()
  {
      Target target = new Target(100);
      DamageSystem damageSystem = new DamageSystem(30);
      damageSystem.attack(target);
      assertEquals(70,target.getCurrentHealth());
  }
    @Test
    void ReturnDamage()
    {
        DamageSystem damageSystem = new DamageSystem(15);

        assertEquals(15, damageSystem.getBaseDamage());
    }
    @Test
    void RejetDamage()
    {
        assertThrows(IllegalArgumentException.class,
                () -> new DamageSystem(-5));
    }

}
