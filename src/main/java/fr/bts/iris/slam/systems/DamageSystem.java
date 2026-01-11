package fr.bts.iris.slam.systems;

import fr.bts.iris.slam.target.Target;

public class DamageSystem
{
    private final int baseDamage;


    public DamageSystem(int baseDamage) {
        if (baseDamage < 0)
        {
            throw new IllegalArgumentException("Les dégâts de base ne peuvent pas être négatifs");
        }
        this.baseDamage = baseDamage;
    }


    public int getBaseDamage() {
        return baseDamage;
    }


    public void attack(Target target)
    {
        if (target == null) {
            throw new IllegalArgumentException("La cible ne peut pas être nulle");
        }
        target.takeDamage(baseDamage);
    }

}
