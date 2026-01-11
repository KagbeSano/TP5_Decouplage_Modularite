package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Enchantable;

public class CurseEnchantment implements Enchantable {
   private final int n;
   private Enchantable next;
public CurseEnchantment(int n)
{
    if (n<0)
    {
        throw new IllegalArgumentException("n doit etre positif");
    }
    this.n = n;
}

    @Override
    public int modifyValue(int baseValue)
    {
        int newValue = baseValue - n;
        if (next != null)
        {
            return  next.modifyValue(newValue);
        }
        return newValue;
    }
    @Override
    public String modifyName(String baseName)
    {
        String newName = "Cursed" + baseName;
        if (next != null)
        {
            return  next.modifyName(newName);
        }
        return newName;
    }

    @Override
    public void setNext(Enchantable next) {
        this.next = next;
    }
}
