package eu.telecomnancy.rpg;

import java.util.Random;


public class Wizard extends GameCharacter {

    private int intelligence;

    public Wizard(String name) {
        super(name);
        intelligence = getLevel() * 10+new Random().nextInt(10);
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }
    
    public Wizard clone() {
        WizardCreator wizCreator = new WizardCreator() ;
        Wizard newWizard = wizCreator.createCharacter(getName());
        newWizard.setHealth(this.getHealth());
        newWizard.setExperiencePoints(this.getExperiencePoints());
        newWizard.setLevel(this.getLevel());
        newWizard.setIntelligence(this.getIntelligence());
        return newWizard ;
    }
        
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public void attack(GameCharacter target) {
        super.attack(target);
        DamageVisitor visitor = new DamageVisitor(this, intelligence);
        target.accept(visitor);  // target accepte le visiteur de dégats
    }
    
}
