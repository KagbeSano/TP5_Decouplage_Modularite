package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.capabilities.Enchantable;

public class HolyEnchantment implements Enchantable {
    private Enchantable next;

    @Override
    public int modifyValue(int baseValue) {
        int newValue = baseValue + 20;
        if (next != null)
        {
            return next.modifyValue(newValue);
        }
        return newValue;
    }

    @Override
    public String modifyName(String baseName) {
        String newName = "Holy" + baseName;
        if (next != null)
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
