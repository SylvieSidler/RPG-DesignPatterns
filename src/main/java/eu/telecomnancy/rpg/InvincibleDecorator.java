package eu.telecomnancy.rpg;

public class InvincibleDecorator extends Decorator {

    public InvincibleDecorator(GameCharacter character) {
        super(character);
    }

    @Override
    public int getHealth() {
        return Math.max(super.getHealth(), 10);
    }

    @Override
    public void setHealth(int health) {
        health = Math.max(health, 10);
        super.setHealth(health);
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return super.toString() + " (Invincible)";
    }
}
