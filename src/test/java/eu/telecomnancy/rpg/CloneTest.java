package eu.telecomnancy.rpg;

import org.junit.jupiter.api.Test;

public class CloneTest {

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

        assert(warrior != newWarrior);
        assert(wizard != newWizard);
        assert(healer != newHealer);
        assert(warrior.getName().equals(newWarrior.getName()));
        assert(wizard.getName().equals(newWizard.getName()));
        assert(healer.getName().equals(newHealer.getName()));
        assert(warrior.getHealth() == newWarrior.getHealth());
        assert(wizard.getHealth() == newWizard.getHealth());
        assert(healer.getHealth() == newHealer.getHealth());
        assert(warrior.getLevel() == newWarrior.getLevel());
        assert(wizard.getLevel() == newWizard.getLevel());
        assert(healer.getLevel() == newHealer.getLevel());
        assert(warrior.getExperiencePoints() == newWarrior.getExperiencePoints());
        assert(wizard.getExperiencePoints() == newWizard.getExperiencePoints());
        assert(healer.getExperiencePoints() == newHealer.getExperiencePoints());
        assert(warrior.getStrength() == newWarrior.getStrength());
        assert(wizard.getIntelligence() == newWizard.getIntelligence());
        assert(healer.getWisdom() == newHealer.getWisdom());
    }

    @Test
    void testCloneTeam() {
        WarriorCreator warriorFactory = new WarriorCreator();
        WizardCreator wizardFactory = new WizardCreator();
        HealerCreator healerFactory = new HealerCreator();

        // Création persos via factories
        Warrior warrior = warriorFactory.createCharacter("ducky");
        Wizard wizard = wizardFactory.createCharacter("martinpecheur");
        Healer healer = healerFactory.createCharacter("craw");
        Team T = new Team("superéquipe");
        T.addPlayer(healer); 
        T.addPlayer(warrior);
        T.addPlayer(wizard);

        // cloner team via prototypes
        Team newTeam = T.clone();
        
        System.out.println("------ originale");
        System.out.println(T);
        System.out.println("------ clonée");
        System.out.println(newTeam);
        assert(T.toString().equals(newTeam.toString()));
    }
}