package fr.bts.iris.slam.systems;
import fr.bts.iris.slam.capabilities.Enchantable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class EnchantableChainTest {

    @Test
    void shouldChainMultipleEnchantments() {
        Enchantable fire = new FireEnchantment(10);
        Enchantable ice = new IceEnchantment();
        Enchantable curse = new CurseEnchantment(5);

        fire.setNext(ice);
        ice.setNext(curse);

        int result = fire.modifyValue(50); // (50+10)×1.5−5 = 85

        assertEquals(85, result);
    }

    // TODO: Ajouter d'autres tests pour s'assurer du chaînage côté value et name
   @Test
    void  shouldWorkWithSingleEnchantment()
   {
       Enchantable fire = new FireEnchantment(10);
       int result = fire.modifyValue(50);
       assertEquals(60,result);
   }
   @Test
    void shouldChainNamesCorrectly()
   {
       Enchantable fire = new FireEnchantment(10);
       Enchantable ice = new IceEnchantment();
       Enchantable curse = new CurseEnchantment(5);
       fire.setNext(ice);
       ice.setNext(curse);

       String result = fire.modifyName("Sword");
       assertEquals("Curse Frozen Flaming Sword",result);
   }
   @Test
   void shouldChainValueCorrectly()
   {
       Enchantable ice = new IceEnchantment();
       Enchantable curse = new CurseEnchantment(5);
       ice.setNext(curse);

       int result = ice.modifyValue(50);
       assertEquals(70,result);
   }
}
