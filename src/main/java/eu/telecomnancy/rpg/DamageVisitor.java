package eu.telecomnancy.rpg;

public class DamageVisitor implements Visitor {

    private GameCharacter damageDealer;
    private int degats;

    public DamageVisitor() {
        this.damageDealer = null;
        this.degats = -1;
    }

    public DamageVisitor(GameCharacter attacker, int degats) {
        this.damageDealer = attacker;
        this.degats = degats;
    }

    public void visit(Visitable v) {
        // par défaut on inflige 10 de dégats 
        // si c'est des dégats de perso à perso on utilise la stratégie pour déterminer les dégats
        if (v instanceof GameCharacter) {
            GameCharacter target = (GameCharacter) v;
            if (degats ==-1 && damageDealer == null) {
                target.setHealth(target.getHealth() - 10); 
            } else {
                applyDamage(target);
            }
        }
    }

    private void applyDamage(GameCharacter target) {
        int damage = damageDealer.getStrategy().calculateDamageDealt(degats); // récupère les dégats infligés par l'attaquant
        damage = target.getStrategy().calculateDamageReceived(damage); // modifie en fonction de la stratégie du défenseur
        target.setHealth(target.getHealth() - damage); // applique les dégats
    }

}

