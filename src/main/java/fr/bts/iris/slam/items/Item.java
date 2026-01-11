package fr.bts.iris.slam.items;

import fr.bts.iris.slam.capabilities.Enchantable;

public abstract class Item {
   private  final String name;
    protected Enchantable enchantmentChain;

    public Item(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }
        public void setEnchantments(Enchantable first)
        {
           this.enchantmentChain = first;
       }
    public Enchantable getEnchantments()
    {
        return enchantmentChain;
    }
}
