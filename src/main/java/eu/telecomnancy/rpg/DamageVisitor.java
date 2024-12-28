package eu.telecomnancy.rpg;

public class DamageVisitor implements Visitor {
    private final int damage = 10 ;

    public void visit(Visitable v) {
        if (v instanceof GameCharacter) {
            GameCharacter gc = (GameCharacter) v;
            gc.setHealth(gc.getHealth() - damage);
        }
    }

}

