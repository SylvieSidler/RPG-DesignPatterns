package eu.telecomnancy.rpg;

public class HealerCreator implements CharacterCreator {

    public Healer createCharacter() {
        Healer healer = new Healer(name) ;
        return healer ;
    }
}
