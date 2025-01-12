package eu.telecomnancy.rpg;

public class WoundedState implements State {
    private GameCharacter character;

    public WoundedState(GameCharacter character) {
        this.character = character;
    }

    @Override
    public void onEnterState() {
        System.out.println(character.getName() + " is now in WoundedState.");
    }

    @Override
    public void onUpdate() {
        if (character.getHealth()<=0) character.setState(new DeadState(character));
        System.out.println(character.getName() + " is in pain but can still fight.");
    }

    @Override
    public void onTryToMove() {
        System.out.println(character.getName() + " moves slowly due to injuries.");
    }

    @Override
    public void onAttack(GameCharacter target) {
        System.out.println(character.getName() + " attacks weakly " + target.getName() + "!");
        character.attack(target);
        onUpdate();
    }
}
