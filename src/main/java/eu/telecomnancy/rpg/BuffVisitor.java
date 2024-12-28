package eu.telecomnancy.rpg;

public class BuffVisitor implements Visitor {
    private static int buff = 10 ;

    public static void setBuff(int i) {
        buff = i;
    }

    public void visit(Visitable v) {
        if (v instanceof GameCharacter) {
            GameCharacter gc = (GameCharacter) v;
            if (gc instanceof Warrior) {
                buff((Warrior) gc);
            } else if (gc instanceof Wizard) {
                buff((Wizard) gc);
            } else if (gc instanceof Healer) {
                buff((Healer) gc);
            }
        }
    }

    public void buff(Warrior wa) {
        wa.setStrength(wa.getStrength() + buff);
    }

    public void buff(Wizard wi) {
        wi.setIntelligence(wi.getIntelligence() + buff);
    }

    public void buff(Healer h) {
        h.setWisdom(h.getWisdom() + buff);
    }

}

