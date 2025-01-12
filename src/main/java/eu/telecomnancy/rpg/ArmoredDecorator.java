package eu.telecomnancy.rpg;

public class ArmoredDecorator extends Decorator {
    private int damageReduction;

    public ArmoredDecorator(GameCharacter character, int damageReduction) {
        super(character);
        this.damageReduction = damageReduction;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public int getDamageReduction() {
        return damageReduction;
    }

    @Override
    public int getHealth() {
        if (character instanceof InvincibleDecorator) {
            InvincibleDecorator characterTemp = (InvincibleDecorator) character;
            return characterTemp.getHealth();
        }
        return super.getHealth();
    }

    @Override
    public void setHealth(int health) {
        if (character instanceof InvincibleDecorator) {
            InvincibleDecorator characterTemp = (InvincibleDecorator) character;
            characterTemp.setHealth(health);
        }
        super.setHealth(health);
    }

    @Override
    public String toString() {
        return super.toString() + " (Armored)";
    }
}