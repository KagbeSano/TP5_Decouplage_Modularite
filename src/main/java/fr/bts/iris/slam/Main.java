package fr.bts.iris.slam;
import fr.bts.iris.slam.capabilities.Damaging;
import fr.bts.iris.slam.items.Dagger;
import fr.bts.iris.slam.items.StunningMace;
import fr.bts.iris.slam.strategies.EnchantableDamaging;
import fr.bts.iris.slam.strategies.EnchantableHealing;
import fr.bts.iris.slam.systems.*;
import fr.bts.iris.slam.target.Target;

public class Main {

    public static void main(String[] args) {
        //=======================================================
        Target enemy = new Target(100);
        Target ally = new Target(100);

        System.out.println("PV ennemi départ : " + enemy.getCurrentHealth());
        System.out.println("PV allié départ : " + ally.getCurrentHealth());

      //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
        EnchantableDamaging criticalDamage = new CriticalDamageStrategy(30, 0.3);
        Damaging stunDamage = new StunDamageStrategy(20, 0.5, 2.0);
        EnchantableHealing basicHeal = new BasicHealingStrategy(40);

        //###################################################################
        Dagger dagger = new Dagger("Shadow Dagger", criticalDamage);
        StunningMace mace = new StunningMace("Earth Mace", stunDamage);
        DruidStaff druidStaff = new DruidStaff("Crit Staff", criticalDamage, basicHeal);

        //@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
        System.out.println("\nLe Dagger attaque !");
        dagger.attack(enemy);
        System.out.println("PV ennemi après Dagger : " + enemy.getCurrentHealth());

        System.out.println("\nLa Mace attaque !");
        mace.attack(enemy);
        System.out.println("PV ennemi après Mace : " + enemy.getCurrentHealth());
        System.out.println("Ennemi étourdi ? " + enemy.isStunned());

        System.out.println("\nLe DruidStaff soigne !");
        ally.takeDamage(50);
        druidStaff.heal(ally);
        System.out.println("PV allié après soin : " + ally.getCurrentHealth());

        System.out.println("\nLe DruidStaff attaque avec critique possible !");
        druidStaff.attack(enemy);
        System.out.println("PV ennemi final : " + enemy.getCurrentHealth());
    }
}

