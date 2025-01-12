package eu.telecomnancy.rpg;

import java.util.Random;

public class Healer extends GameCharacter {

    private int wisdom;

    public Healer(String name) {
        super(name);
        wisdom = getLevel() * 10+new Random().nextInt(10);
    }

    public int getWisdom() {
        return wisdom;
    }

    public void setWisdom(int wisdom) {
        this.wisdom = wisdom;
    }

    public Healer clone() {
        HealerCreator healCreator = new HealerCreator() ;
        Healer Heal = healCreator.createCharacter(getName());
        Heal.setHealth(this.getHealth());
        Heal.setExperiencePoints(this.getExperiencePoints());
        Heal.setLevel(this.getLevel());
        Heal.setWisdom(this.getWisdom());
        return Heal ;
    }
    
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public void attack(GameCharacter target) {
        super.attack(target);
        DamageVisitor visitor = new DamageVisitor(this, wisdom);
        target.accept(visitor);  // target accepte le visiteur de dégats
    }

}
