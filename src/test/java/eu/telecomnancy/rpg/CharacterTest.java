package eu.telecomnancy.rpg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CharacterTest {
    @Test
    void testCreateCharacter() {
        Warrior warrior = new Warrior("test");
        assertEquals(0, warrior.getHealth());
    }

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
    
}
