package fr.bts.iris.slam.systems;
import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.items.Item;
import fr.bts.iris.slam.target.Target;

public class PoisonPotion extends Item implements Damaging {

    private final DamageSystem damageSystem;

    public PoisonPotion(String name, int damage)
    {
        super(name);
        this.damageSystem = new DamageSystem(damage);
    }

    @Override
    public void attack(Target target) {
        damageSystem.attack(target);
    }
 @Override
    public int getDamage() {
        return damageSystem.getBaseDamage();
    }
}
