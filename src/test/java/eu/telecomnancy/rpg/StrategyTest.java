package eu.telecomnancy.rpg;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class StrategyTest {

    @Test
    public void testAggressiveStrategy() {

        Warrior attacker = new Warrior("Warrior"); 
        attacker.setStrategy(new AggressiveStrategy());

        Wizard target = new Wizard("Wizard");
        target.setStrategy(new NeutralStrategy());

        int initialTargetHealth = target.getHealth();
        int supposedDamage = attacker.getStrength() * 2;
        attacker.attack(target);
        assertEquals(initialTargetHealth - supposedDamage, target.getHealth(), "Aggressive strategy should double the base damage.");
    }

    @Test
    public void testDefensiveStrategy() {

        Warrior attacker = new Warrior("Warrior");
        attacker.setStrategy(new DefensiveStrategy());
        Wizard target = new Wizard("Wizard");
        target.setStrategy(new NeutralStrategy());

        int initialTargetHealth = target.getHealth();
        int supposedDamage = attacker.getStrength() / 2;
        attacker.attack(target);
        assertEquals(initialTargetHealth - supposedDamage, target.getHealth(), "Defensive strategy should halve the base damage.");
    }

    @Test
    public void testNeutralStrategy() {

        Warrior attacker = new Warrior("Warrior");
        attacker.setStrategy(new NeutralStrategy());
        Wizard target = new Wizard("Wizard");
        target.setStrategy(new NeutralStrategy());

        int initialTargetHealth = target.getHealth();
        attacker.attack(target);
        int supposedDamage = attacker.getStrength();

        assertEquals(initialTargetHealth - supposedDamage, target.getHealth(), "Neutral strategy should deal base damage.");
    }

    @Test
    public void testTargetWithAggressiveStrategy() {

        Warrior attacker = new Warrior("Warrior");
        attacker.setStrategy(new NeutralStrategy());
        Wizard target = new Wizard("Wizard");
        target.setStrategy(new AggressiveStrategy());

        int initialTargetHealth = target.getHealth();
        attacker.attack(target);
        int supposedDamage = attacker.getStrength() * 2; 

        assertEquals(initialTargetHealth - supposedDamage, target.getHealth(), "Aggressive strategy should cause double damage received.");
    }

    @Test
    public void testTargetWithDefensiveStrategy() {

        Warrior attacker = new Warrior("Warrior");
        attacker.setStrategy(new NeutralStrategy());
        Wizard target = new Wizard("Wizard");
        target.setStrategy(new DefensiveStrategy());

        int initialTargetHealth = target.getHealth();
        attacker.attack(target);
        int supposedDamage = attacker.getStrength() / 2;

        assertEquals(initialTargetHealth - supposedDamage, target.getHealth(), "Defensive strategy should halve the damage received.");
    }

    @Test
    public void testChangingStrategy() {

        Warrior attacker = new Warrior("Warrior");
        attacker.setStrategy(new NeutralStrategy());
        Wizard target = new Wizard("Wizard");
        target.setStrategy(new DefensiveStrategy());

        int initialTargetHealth = target.getHealth();
        int supposedDamage = attacker.getStrength() / 2;
        attacker.attack(target);

        assertEquals(initialTargetHealth - supposedDamage, target.getHealth(), "Defensive strategy should halve the damage received.");
        
        attacker.setStrategy(new NeutralStrategy());
        target.setStrategy(new AggressiveStrategy());
        initialTargetHealth = target.getHealth();
        supposedDamage = attacker.getStrength() * 2; // TODO
        attacker.attack(target);

        assertEquals(initialTargetHealth - supposedDamage, target.getHealth(), "Aggressive strategy should halve the damage received.");

        attacker.setStrategy(new AggressiveStrategy());
        target.setStrategy(new AggressiveStrategy());
        initialTargetHealth = target.getHealth();
        attacker.attack(target);
        supposedDamage = attacker.getStrength() * 2 * 2; // TODO

        assertEquals(initialTargetHealth - supposedDamage, target.getHealth(), "Aggressive strategy should halve the damage received.");

        attacker.setStrategy(new DefensiveStrategy());
        target.setStrategy(new AggressiveStrategy());
        initialTargetHealth = target.getHealth();
        attacker.attack(target);
        supposedDamage = attacker.getStrength() / 2 * 2; // TODO

        assertEquals(initialTargetHealth - supposedDamage, target.getHealth(), "Aggressive strategy should halve the damage received.");
    }
}
