package fr.bts.iris.slam.systems;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HolyEnchantmentTest
{
    @Test
    void shouldAddTwentyHolyEnchantment()
    {
        HolyEnchantment  holy = new HolyEnchantment();
        int result = holy.modifyValue(50);
        assertEquals(70,result);
    }
    @Test
    void shouldAddHolyPrefix()
    {
        HolyEnchantment  holy = new HolyEnchantment();
        String result = holy.modifyName("Holy");
        assertEquals("Holy Sword",result);
    }
}
