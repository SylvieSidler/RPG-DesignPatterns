package eu.telecomnancy.rpg;

public class DeathObserver extends Observer {
    private boolean died = false; 
    private GameCharacter character;

    public DeathObserver(GameCharacter character) {
        this.character = character;
    }

    public boolean getDied() {
        return died;
    }

    public void update() {
        int health = character.getHealth();
        if (health <= 0) {
            died = true;
            System.out.println("Character "+ character.getName() +" died");
        }
    }

}