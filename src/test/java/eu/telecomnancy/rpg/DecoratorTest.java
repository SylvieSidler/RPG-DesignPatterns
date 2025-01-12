package eu.telecomnancy.rpg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class DecoratorTest {
    private static GameCharacter warrior;

    @BeforeAll
    public static void setUp() {
        WarriorCreator warriorFactory = new WarriorCreator();
        warrior = warriorFactory.createCharacter("ducky");
    }

    @Test
    public void testDecorators() {
        warrior.setHealth(10);
        assertEquals(10, warrior.getHealth());

        InvincibleDecorator warriorInvincible = new InvincibleDecorator(warrior);
        warriorInvincible.setHealth(0);
        assertEquals(10, warriorInvincible.getHealth());

        ArmoredDecorator warriorArmored = new ArmoredDecorator(warrior, 7); // Réduction de 5 dégâts
        int previousHealthW2 = warriorArmored.getHealth();
        int supposedDamage = 10-7; // 10 dégats par defaut -7 d'armure
        Visitor damage = new DamageVisitor();
        warriorArmored.accept(damage);
        assertEquals(previousHealthW2 - supposedDamage, warriorArmored.getHealth());

        ArmoredDecorator warriorInvincibleArmored = new ArmoredDecorator(new InvincibleDecorator(warrior), 6);
        int previousHealthW3 = warriorInvincibleArmored.getHealth();
        supposedDamage = 10-6; // 10 dégats par defaut -6 d'armure
        warriorInvincibleArmored.accept(damage);
        assertEquals(previousHealthW3 - supposedDamage, warriorInvincibleArmored.getHealth());
        warriorInvincibleArmored.setHealth(0);
        assertEquals(10, warriorInvincibleArmored.getHealth());
    }
    @Test
    public void testInvincible() {
        GameCharacter invincibleWarrior = new InvincibleDecorator(warrior);
        WizardCreator wizardFactory = new WizardCreator();
        Wizard wizard = wizardFactory.createCharacter("martinpecheur");
        wizard.setIntelligence(150);
        wizard.attack(invincibleWarrior); 
        assertEquals(10, invincibleWarrior.getHealth());

        GameCharacter invincibleWarrior2 = new InvincibleDecorator(warrior);
        invincibleWarrior2.setHealth(-1);
        assertEquals(10, invincibleWarrior2.getHealth());

    }
    @Test
    public void testArmored() {
        GameCharacter warriorArmored = new ArmoredDecorator(warrior, 5); // Réduction de 5 dégâts
        int previousHealthW = warriorArmored.getHealth(); // 100 HP par défaut
        int supposedDamage = 10-5; // 10 dégats par defaut -5 d'armure
        Visitor damage = new DamageVisitor();
        warriorArmored.accept(damage);
        assertEquals(previousHealthW - supposedDamage, warriorArmored.getHealth()); 
        
        GameCharacter warriorArmored2 = new ArmoredDecorator(warrior, 8); // Réduction de 5 dégâts
        int previousHealthW2 = warriorArmored2.getHealth();
        supposedDamage = 10-8; // 10 dégats par defaut -8 d'armure
        warriorArmored2.accept(damage);
        assertEquals(previousHealthW2 - supposedDamage, warriorArmored2.getHealth());
    }
}