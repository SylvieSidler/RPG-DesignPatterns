package eu.telecomnancy.rpg;



public abstract class GameCharacter implements Prototype, Visitable {

    private final String name;
    private int health;
    private int experiencePoints;
    private int level;
    private Strategy strategy;    


    public GameCharacter(String name) {
        this.name = name;
        this.experiencePoints = 0;
        this.level = 1;
        this.health = 100;
    }

    
    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getExperiencePoints() {
        return experiencePoints;
    }

    public void setExperiencePoints(int xp) {
        this.experiencePoints = xp;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String toString() {
        return name + " (Level " + level + ") with " + health + " HP and " + experiencePoints + " XP";
    }

    public GameCharacter clone() {
        return this.clone();
    }

    public void setStrategy(Strategy s) {
        this.strategy = s;
    }
    public Strategy getStrategy() {
        return this.strategy;
    }

    public void attack(GameCharacter target) {
        strategy.executeDamage(this, target);
    }

}
