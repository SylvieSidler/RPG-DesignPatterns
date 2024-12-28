package eu.telecomnancy.rpg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CharacterTest {
    @Test
    void testCreateCharacter() {
        Warrior warrior = new Warrior("test");
        assertEquals(100, warrior.getHealth());
        assertEquals(1, warrior.getLevel());
        assertEquals("test", warrior.getName());
        assertEquals(0, warrior.getExperiencePoints());

        // using Factory
        WarriorCreator warriorFactory = new WarriorCreator();
        Warrior warrior2 = warriorFactory.createCharacter("ducky");
        assertEquals(100, warrior2.getHealth());
        assertEquals(1, warrior2.getLevel());
        assertEquals("ducky", warrior2.getName());
        assertEquals(0, warrior2.getExperiencePoints());

    }

    @Test
    void testCloneCharacter() {
        WarriorCreator warriorFactory = new WarriorCreator();
        WizardCreator wizardFactory = new WizardCreator();
        HealerCreator healerFactory = new HealerCreator();

        // Création persos via factories
        Warrior warrior = warriorFactory.createCharacter("ducky");
        Wizard wizard = wizardFactory.createCharacter("martinpecheur");
        Healer healer = healerFactory.createCharacter("craw");

        // dupliquer persos + team via prototypes
        Warrior newWarrior = warrior.clone();
        Wizard newWizard = wizard.clone();
        Healer newHealer = healer.clone();

        // Affichage des personnages
        System.out.println("------ Jango");
        System.out.println(warrior);
        System.out.println(wizard);
        System.out.println(healer);
        System.out.println("------ Bobas");
        System.out.println(newWarrior);
        System.out.println(newWizard);
        System.out.println(newHealer);
    }

    @Test
    void testVisitor() {
        WarriorCreator warriorFactory = new WarriorCreator();
        WizardCreator wizardFactory = new WizardCreator();
        HealerCreator healerFactory = new HealerCreator();
        Warrior warrior = warriorFactory.createCharacter("ducky");
        Wizard wizard = wizardFactory.createCharacter("martinpecheur");
        Healer healer = healerFactory.createCharacter("craw");

        // Création du visiteur
        Visitor buff = new BuffVisitor();
        Visitor heal = new HealVisitor();
        Visitor damage = new DamageVisitor();

        // Visite des personnages
        int previousStrength = warrior.getStrength();
        int previousIntelligence = wizard.getIntelligence();
        int previousWisdom = healer.getWisdom();
        warrior.accept(buff);
        wizard.accept(buff);
        healer.accept(buff);
        assertEquals(previousStrength+10, warrior.getStrength());
        assertEquals(previousIntelligence+10, wizard.getIntelligence());
        assertEquals(previousWisdom+10, healer.getWisdom());
        warrior.accept(heal);
        wizard.accept(heal);
        healer.accept(heal);
        assertEquals(110, warrior.getHealth());
        assertEquals(110, wizard.getHealth());
        assertEquals(110, healer.getHealth());
        warrior.accept(damage);
        wizard.accept(damage);
        healer.accept(damage);
        assertEquals(100, warrior.getHealth());
        assertEquals(100, wizard.getHealth());
        assertEquals(100, healer.getHealth());
    }
    
}
