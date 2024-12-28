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
        return Heal ;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

}
