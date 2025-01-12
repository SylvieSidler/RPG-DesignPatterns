package eu.telecomnancy.rpg;

public abstract class Decorator extends GameCharacter {

    protected final GameCharacter character; 
    protected int attribute;
    protected String type;

    public Decorator(GameCharacter character) {
        super(character.getName()); // Call to the appropriate GameCharacter constructor
        this.character = character;
        if (character instanceof Warrior) {
            Warrior warrior = (Warrior) character;
            attribute = warrior.getStrength();
            type = "Warrior";
        } else if (character instanceof Wizard) {
            Wizard wizard = (Wizard) character;
            attribute = wizard.getIntelligence();
            type = "Wizard";
        } else if (character instanceof Healer) {
            Healer healer = (Healer) character;
            attribute = healer.getWisdom();
            type = "Healer";
        }
    }

    public int getAttribute() {
        return attribute;
    }
    public String getType() {
        return character.getName();
    }
    
}
