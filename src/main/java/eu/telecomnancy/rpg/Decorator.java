package eu.telecomnancy.rpg;

public abstract class Decorator extends GameCharacter {

    protected final GameCharacter character; 
    protected int attribute;

    public Decorator(GameCharacter character) {
        super(character.getName()); // Call to the appropriate GameCharacter constructor
        this.character = character;
    }

      // if (character instanceof Warrior) {
        //     Warrior warrior = (Warrior) character;
        //     attribute = warrior.getStrength();
        // } else if (character instanceof Wizard) {
        //     Wizard wizard = (Wizard) character;
        //     attribute = wizard.getIntelligence();
        // } else if (character instanceof Healer) {
        //     Healer healer = (Healer) character;
        //     attribute = healer.getWisdom();
        // }
    
}
