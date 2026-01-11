package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Enchantable;

public class IceEnchantment implements Enchantable
{
    private Enchantable next;

    @Override
    public int modifyValue(int baseValue) {
        int newValue = (int)(baseValue * 1.5);
        if(next!=null)
        {
           return next.modifyValue(newValue);
        }
        return newValue;
    }

    @Override
    public String modifyName(String baseName) {
        String newName = "Frozen" + baseName;
        if (next!=null)
        {
            return next.modifyName(newName);
        }
        return newName;
    }

    @Override
    public void setNext(Enchantable next) {
        this.next = next;
    }
}
