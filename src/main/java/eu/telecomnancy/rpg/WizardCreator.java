package eu.telecomnancy.rpg;

public class WizardCreator implements CharacterCreator{

    public Wizard createCharacter(String name) {
        Wizard wizard = new Wizard(name) ;
        return wizard ;
    }
}
