package eu.telecomnancy.rpg;

public class DamageVisitor implements Visitor {

    private GameCharacter damageDealer;
    private int degats;

    public DamageVisitor() { // si dégats non spécifiés, on note -1 et on infligera 10 
        this.damageDealer = null;
        this.degats = -1;
    }

    public DamageVisitor(GameCharacter attacker, int degats) { // si dégats : attaque d'un perso à un autre
        this.damageDealer = attacker;
        this.degats = degats;
    }

    public void visit(Visitable v) {
        // par défaut on inflige 10 de dégats 
        // si c'est des dégats de perso à perso on utilise applyDamage() pour déterminer les dégats
        if (v instanceof ArmoredDecorator) {
            ArmoredDecorator targetArmored = (ArmoredDecorator) v;
            if (degats ==-1 && damageDealer == null) {
                int actualDamage = 10 - targetArmored.getDamageReduction(); // récupère les dégats infligés par l'attaquant
                targetArmored.setHealth(targetArmored.getHealth() - actualDamage); 
            } else {
                int actualDamage = getDamage(targetArmored) - targetArmored.getDamageReduction(); // récupère les dégats infligés par l'attaquant
                targetArmored.setHealth(targetArmored.getHealth() - actualDamage ); 
            }
        } else {
            GameCharacter target = (GameCharacter) v;
            if (degats ==-1 && damageDealer == null) {
                target.setHealth(target.getHealth() - 10); 
            } else {
                int actualDamage = getDamage(target);
                target.setHealth(target.getHealth() - actualDamage); // applique les dégats
            }
            target.getState().onUpdate();
        }
        
    }

    private int getDamage(GameCharacter target) {
        int damage = damageDealer.getStrategy().calculateDamageDealt(degats); // récupère les dégats infligés par l'attaquant
        damage = target.getStrategy().calculateDamageReceived(damage); // modifie en fonction de la stratégie du défenseur
        return damage;
    }

}

