package eu.telecomnancy.rpg;

public class WarriorCreator implements CharacterCreator {

    public Warrior createCharacter(String name) {
        Warrior warrior = new Warrior(name) ;
        return warrior ;
    }
}
