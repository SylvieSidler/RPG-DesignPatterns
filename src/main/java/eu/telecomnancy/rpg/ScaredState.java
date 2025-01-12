package eu.telecomnancy.rpg;

public class ScaredState implements State {
    private GameCharacter character;

    public ScaredState(GameCharacter character) {
        this.character = character;
    }

    @Override
    public void onEnterState( ) {
        System.out.println(character.getName() + " is now in ScaredState.");
    }

    @Override
    public void onUpdate() {
        if (character.getHealth() > 100) {
            character.setState(new NormalState(character));
        } 
        else if (character.getHealth() < 50) {
            character.setState(new WoundedState(character));
        }
        if (character.getHealth() <= 0) {
            character.setState(new DeadState(character));}
        System.out.println(character.getName() + " is scared but can still fight.");
    }

    @Override
    public void onTryToMove() {
        System.out.println(character.getName() + " moves rapidly because it is scared.");
    }

    @Override
    public void onAttack(GameCharacter target) {
        System.out.println(character.getName() + " attacks " + target.getName() + "!");
        character.attack(target);
        onUpdate();
    }
    
}