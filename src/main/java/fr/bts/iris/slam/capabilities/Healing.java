package fr.bts.iris.slam.capabilities;
import fr.bts.iris.slam.target.Target;
public interface Healing
{
    void heal(Target target);

    int getHealPower();
}
