package eu.telecomnancy.rpg;

public class DeadState implements State {

        private GameCharacter character;
    
        public DeadState(GameCharacter character) {
            this.character = character;
        }
    
        @Override
        public void onEnterState() {
            System.out.println(character.getName() + " is now in DeadState.");
        }
    
        @Override
        public void onUpdate() {
            System.out.println(character.getName() + " is dead and cannot act.");
        }
    
        @Override
        public void onTryToMove() {
            System.out.println(character.getName() + " can't move because they are dead.");
        }
    
    @Override
    public void onAttack(GameCharacter target) {
        System.out.println(character.getName() + " can't attack because they are dead.");
    }
    
}
