package fr.bts.iris.slam.systems;
import fr.bts.iris.slam.capabilities.Healing;
import fr.bts.iris.slam.items.Item;
import fr.bts.iris.slam.target.Target;

public class HealthPotion extends Item implements Healing
{
    private final HealingSystem healingSystem;

    public HealthPotion(String name, int healPower)
    {
        super(name); // initialise le nom via Item
        this.healingSystem = new HealingSystem(healPower);
    }
  @Override
    public void heal(Target target) {
        healingSystem.heal(target);
    }
  @Override
    public int getHealPower() {
        return healingSystem.getHealAmount();
    }
}
