package fr.bts.iris.slam.systems;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IceEnchantmentTest
{
 @Test
    void shouldMultiplyValueByOnePointFive(){
     IceEnchantment ice = new IceEnchantment();
     int result = ice.modifyValue(50);
     assertEquals(75,result);
}
  @Test
    void shouldAddFrozenPrefix(){
    IceEnchantment ice = new IceEnchantment();
    String result = ice.modifyName("Sword");
    assertEquals("Fronzen Sword",result);
  }
    void shouldChainWithOtherEnchantments() {
        IceEnchantment ice = new IceEnchantment();
        FireEnchantment fire = new FireEnchantment(10);

        ice.setNext(fire);

        int result = ice.modifyValue(40);
        assertEquals(70, result);
    }

}
