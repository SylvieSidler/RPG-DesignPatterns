package eu.telecomnancy.rpg;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class StrategyTest {

    @Test
    public void testAggressiveStrategy() {
        GameCharacter attacker = new Warrior("Warrior");
        attacker.setStrategy(new AggressiveStrategy());
        GameCharacter target = new Wizard("Wizard");
        target.setStrategy(new NeutralStrategy());

        int initialTargetHealth = target.getHealth();
        attacker.attack(target);

        assertEquals(initialTargetHealth - 20, target.getHealth(), "Aggressive strategy should double the base damage.");
    }

    @Test
    public void testDefensiveStrategy() {

        GameCharacter attacker = new Warrior("Warrior");
        attacker.setStrategy(new DefensiveStrategy());
        GameCharacter target = new Wizard("Wizard");
        target.setStrategy(new NeutralStrategy());

        int initialTargetHealth = target.getHealth();
        attacker.attack(target);

        assertEquals(initialTargetHealth - 5, target.getHealth(), "Defensive strategy should halve the base damage.");
    }

    @Test
    public void testNeutralStrategy() {

        GameCharacter attacker = new Warrior("Warrior");
        attacker.setStrategy(new NeutralStrategy());
        GameCharacter target = new Wizard("Wizard");
        target.setStrategy(new NeutralStrategy());

        int initialTargetHealth = target.getHealth();
        attacker.attack(target);

        assertEquals(initialTargetHealth - 10, target.getHealth(), "Neutral strategy should deal base damage.");
    }

    @Test
    public void testTargetWithAggressiveStrategy() {

        GameCharacter attacker = new Warrior("Warrior");
        attacker.setStrategy(new NeutralStrategy());
        GameCharacter target = new Wizard("Wizard");
        target.setStrategy(new AggressiveStrategy());

        int initialTargetHealth = target.getHealth();
        attacker.attack(target);

        assertEquals(initialTargetHealth - 20, target.getHealth(), "Aggressive strategy should cause double damage received.");
    }

    @Test
    public void testTargetWithDefensiveStrategy() {

        GameCharacter attacker = new Warrior("Warrior");
        attacker.setStrategy(new NeutralStrategy());
        GameCharacter target = new Wizard("Wizard");
        target.setStrategy(new DefensiveStrategy());

        int initialTargetHealth = target.getHealth();
        attacker.attack(target);

        assertEquals(initialTargetHealth - 5, target.getHealth(), "Defensive strategy should halve the damage received.");
    }

    @Test
    public void testChangingStrategy() {

        GameCharacter attacker = new Warrior("Warrior");
        attacker.setStrategy(new NeutralStrategy());
        GameCharacter target = new Wizard("Wizard");
        target.setStrategy(new DefensiveStrategy());

        int initialTargetHealth = target.getHealth();
        attacker.attack(target);

        assertEquals(initialTargetHealth - 5, target.getHealth(), "Defensive strategy should halve the damage received.");
        
        attacker.setStrategy(new NeutralStrategy());
        target.setStrategy(new AggressiveStrategy());
        initialTargetHealth = target.getHealth();
        attacker.attack(target);

        assertEquals(initialTargetHealth - 20, target.getHealth(), "Aggressive strategy should halve the damage received.");

        attacker.setStrategy(new AggressiveStrategy());
        target.setStrategy(new AggressiveStrategy());
        initialTargetHealth = target.getHealth();
        attacker.attack(target);

        assertEquals(initialTargetHealth - 40, target.getHealth(), "Aggressive strategy should halve the damage received.");

        attacker.setStrategy(new DefensiveStrategy());
        target.setStrategy(new AggressiveStrategy());
        initialTargetHealth = target.getHealth();
        attacker.attack(target);

        assertEquals(initialTargetHealth - 10, target.getHealth(), "Aggressive strategy should halve the damage received.");
    }
}
