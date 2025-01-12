package eu.telecomnancy.rpg;

import java.util.Random;

public class Warrior extends GameCharacter {
    private int strength;

    public Warrior(String name) {
        super(name);
        strength = getLevel() * 10+new Random().nextInt(10);
    }

    public int getStrength() {
        return strength;
    }
    
    public void setStrength(int strength) {
        this.strength = strength;
    }
    
    public Warrior clone() {
        WarriorCreator warCreator = new WarriorCreator() ;
        Warrior newWarrior = warCreator.createCharacter(getName());
        newWarrior.setHealth(this.getHealth());
        newWarrior.setExperiencePoints(this.getExperiencePoints());
        newWarrior.setLevel(this.getLevel());
        newWarrior.setStrength(this.strength);
        return newWarrior ;
    }
    
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
    
    @Override
    public void attack(GameCharacter target) {
        super.attack(target);
        DamageVisitor visitor = new DamageVisitor(this, strength);
        target.accept(visitor);  // target accepte le visiteur de dégats
    }

}
