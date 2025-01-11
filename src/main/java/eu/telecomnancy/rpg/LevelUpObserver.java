package eu.telecomnancy.rpg;

public class LevelUpObserver extends Observer {
    private boolean leveledUp = false;
    private GameCharacter character;
    private int prevLevel = 0;

    public LevelUpObserver(GameCharacter character) {
        this.character = character;
        this.prevLevel = character.getLevel();
    }

    public boolean getLeveledUp() {
        return leveledUp;
    }

    public void update() {        
        int level = character.getLevel();
        if (level > prevLevel) {
            leveledUp = true;
            prevLevel = level;
            System.out.println("Character "+ character.getName() +" leveled up to level " + level);
        }
    }
    
}