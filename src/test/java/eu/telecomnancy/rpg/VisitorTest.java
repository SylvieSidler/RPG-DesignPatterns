package eu.telecomnancy.rpg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class VisitorTest {

    @Test
    void testDamage() {
        WarriorCreator warriorFactory = new WarriorCreator();
        WizardCreator wizardFactory = new WizardCreator();
        HealerCreator healerFactory = new HealerCreator();
        Warrior warrior = warriorFactory.createCharacter("ducky");
        Wizard wizard = wizardFactory.createCharacter("martinpecheur");
        Healer healer = healerFactory.createCharacter("craw");

        // Création du visiteur de base -> 10 de dégats
        Visitor damage = new DamageVisitor();

        int previousHealthW = warrior.getHealth();
        int previousHealthWi = wizard.getHealth();
        int previousHealthH = healer.getHealth();

        warrior.accept(damage);
        wizard.accept(damage);
        healer.accept(damage);
        assertEquals(previousHealthW - 10, warrior.getHealth());
        assertEquals(previousHealthWi - 10, wizard.getHealth());
        assertEquals(previousHealthH - 10, healer.getHealth());
    }

    @Test
    void testBuffer() {
        WarriorCreator warriorFactory = new WarriorCreator();
        WizardCreator wizardFactory = new WizardCreator();
        HealerCreator healerFactory = new HealerCreator();
        Warrior warrior = warriorFactory.createCharacter("ducky");
        Wizard wizard = wizardFactory.createCharacter("martinpecheur");
        Healer healer = healerFactory.createCharacter("craw");

        Visitor buff = new BuffVisitor();

        int previousStrength = warrior.getStrength();
        int previousIntelligence = wizard.getIntelligence();
        int previousWisdom = healer.getWisdom();
        warrior.accept(buff);
        wizard.accept(buff);
        healer.accept(buff);

        assertEquals(previousStrength+10, warrior.getStrength());
        assertEquals(previousIntelligence+10, wizard.getIntelligence());
        assertEquals(previousWisdom+10, healer.getWisdom());
    }

    @Test
    void testHeal() {
        WarriorCreator warriorFactory = new WarriorCreator();
        WizardCreator wizardFactory = new WizardCreator();
        HealerCreator healerFactory = new HealerCreator();
        Warrior warrior = warriorFactory.createCharacter("ducky");
        Wizard wizard = wizardFactory.createCharacter("martinpecheur");
        Healer healer = healerFactory.createCharacter("craw");

        Visitor heal = new HealVisitor();      

        int previousHealthW = warrior.getHealth();
        int previousHealthWi = wizard.getHealth();
        int previousHealthH = healer.getHealth();

        warrior.accept(heal);
        wizard.accept(heal);
        healer.accept(heal);

        assertEquals(previousHealthW+10, warrior.getHealth());
        assertEquals(previousHealthWi+10, wizard.getHealth());
        assertEquals(previousHealthH+10, healer.getHealth());
    }

}
