package fr.bts.iris.slam.systems;
import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.strategies.EnchantableDamaging;
import  fr.bts.iris.slam.target.Target;
import  fr.bts.iris.slam.items.Item;

public class Sword extends Item implements Damaging
{

    private final EnchantableDamaging strategy;

    public Sword(String name,  EnchantableDamaging strategy){
        super(name);
        if (strategy == null) {
            throw new IllegalArgumentException("Strategy cannot be null");
        }
        this.strategy = strategy;
    }
   @Override
    public void attack(Target target) {
       strategy.attack(target, getEnchantments());
    }

    @Override
    public int getDamage() {
        return strategy.getDamage(getEnchantments());
    }
}

