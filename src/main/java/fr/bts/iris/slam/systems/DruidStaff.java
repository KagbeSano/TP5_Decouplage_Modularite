package fr.bts.iris.slam.systems;
import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.capabilities.Healing;
import fr.bts.iris.slam.items.Item;
import fr.bts.iris.slam.strategies.EnchantableDamaging;
import fr.bts.iris.slam.strategies.EnchantableHealing;
import  fr.bts.iris.slam.target.Target;
public class DruidStaff extends Item implements Damaging, Healing
{

    private final EnchantableDamaging damagingStrategy;
    private final EnchantableHealing healingStrategy;

    public DruidStaff(String name,EnchantableDamaging damagingStrategy,EnchantableHealing healingStrategy) {
        super(name);

        if (damagingStrategy == null || healingStrategy == null) {
            throw new IllegalArgumentException("Les stratégies ne peuvent pas être null");
        }

        this.damagingStrategy = damagingStrategy;
        this.healingStrategy = healingStrategy;
    }

    @Override
    public void attack(Target target) {
        damagingStrategy.attack(target, getEnchantments());
    }
   @Override
    public void heal(Target target) {
       healingStrategy.heal(target, getEnchantments());
    }
   @Override
    public int getDamage() {
        return damagingStrategy.getDamage(getEnchantments());
    }
    @Override
    public int getHealPower() {
        return healingStrategy.getHealPower(getEnchantments());
    }
}

