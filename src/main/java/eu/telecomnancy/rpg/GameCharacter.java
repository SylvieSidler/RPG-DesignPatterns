package eu.telecomnancy.rpg;

import java.util.ArrayList;

public abstract class GameCharacter implements Prototype, Visitable {

    private final String name;
    private int health;
    private int experiencePoints;
    private int level;
    private Strategy strategy ;
    private ArrayList<Observer> observers = new ArrayList<Observer>();
    private State state;


    public GameCharacter(String name) {
        this.name = name;
        this.experiencePoints = 0;
        this.level = 1;
        this.health = 100;
        this.strategy = new NeutralStrategy();    
        this.state = new NormalState(); 
    }

    
    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
        this.notifyObservers();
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
        this.notifyObservers();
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

    public ArrayList<Observer> getObservers(){
        return observers;
    }
    public void addObserver(Observer o){
        if(!this.observers.contains(o)) {
            this.observers.add(o);
        }
    }
    public void removeObserver(Observer o){
        if(this.observers.contains(o)) {
            this.observers.remove(o);
        }
    }
    public void notifyObservers() {
        for (Observer o : observers){
            o.update();
        }
    }
    
    public void attack(GameCharacter target) {
        state.onAttack(this, target);
        System.out.println(this.getName() + " attacks " + target.getName());
    }
    
    public void request(){

    }
    public void setState(State state) {
        this.state = state;
    }
    public State getState() {
        return state;
    }
}
