package fr.bts.iris.slam.systems;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CurseEnchantmentTest
{
    @Test
    void shouldRemoveDamage()
    {
       CurseEnchantment curse = new CurseEnchantment(10);
       int result = curse.modifyValue(50);
       assertEquals(40,result);
    }
    @Test
    void shouldAddCursedPrefix()
    {
        CurseEnchantment curse = new CurseEnchantment(10);
        String result = curse.modifyName("Sword ");
        assertEquals("Curse Sword",result);
    }
}
