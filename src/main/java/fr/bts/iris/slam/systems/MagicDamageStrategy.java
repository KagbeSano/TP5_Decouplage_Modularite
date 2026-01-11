package fr.bts.iris.slam.systems;
import fr.bts.iris.slam.capabilities.Enchantable;
import fr.bts.iris.slam.strategies.EnchantableDamaging;
import fr.bts.iris.slam.target.Target;

public class MagicDamageStrategy implements EnchantableDamaging {
    private final int baseDamage;

    public MagicDamageStrategy(int baseDamage) {
        this.baseDamage = baseDamage;
    }

    @Override
    public void attack(Target target) {
       attack(target,null);
    }

    @Override
    public int getDamage() {
        return getDamage(null);
    }
    @Override
    public void attack(Target target, Enchantable enchantments) {
        int damage = getDamage(enchantments);
        target.takeDamage(damage);
    }

    @Override
    public int getDamage(Enchantable enchantments) {
        int damage = baseDamage;
        if (enchantments != null) {
            damage = enchantments.modifyValue(damage);
        }
        return damage;
    }
}
