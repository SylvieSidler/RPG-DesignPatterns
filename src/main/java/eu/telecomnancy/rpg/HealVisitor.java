package eu.telecomnancy.rpg;

public class HealVisitor implements Visitor {
    private static int heal = 10 ;

    public static void setHeal(int i) {
        heal = i;
    }

    public void visit(Visitable v) {
        if (v instanceof GameCharacter) {
            GameCharacter gc = (GameCharacter) v;
            gc.setHealth(gc.getHealth() + heal);
            gc.setState(new NormalState());
        }
    }

}

