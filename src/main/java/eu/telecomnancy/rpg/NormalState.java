package eu.telecomnancy.rpg;

public class NormalState implements State {
    private GameCharacter character;

    public NormalState(GameCharacter character) {
        this.character = character;
    }

    @Override
    public void onEnterState() {
        System.out.println(character.getName() + " is now in NormalState.");
    }

    @Override
    public void onUpdate() {
        System.out.println(character.getName() + " is feeling great.");
        if (character.getHealth() <= 50) character.setState(new WoundedState(character));
        if (character.getHealth() >50 && character.getHealth()<100) character.setState(new ScaredState(character));
    }

    @Override
    public void onTryToMove() {
        System.out.println(character.getName() + " moves swiftly.");
    }

    @Override
    public void onAttack(GameCharacter target) {
        System.out.println(character.getName() + " attacks " + target.getName() + "!");
        character.attack(target);
        onUpdate();
    }
}
