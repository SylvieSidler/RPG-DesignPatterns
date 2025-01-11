package eu.telecomnancy.rpg;

public class NeutralStrategy implements Strategy {

    public void executeDamage(GameCharacter attacker, GameCharacter target) {
        int baseDamage = attacker.getStrategy().calculateDamageDealt(10);
        int damage = target.getStrategy().calculateDamageReceived(baseDamage);
        target.setHealth(target.getHealth() - damage); 
    }

    public int calculateDamageReceived(int baseDamage) {
        return baseDamage;
    }

    public int calculateDamageDealt(int baseDamage) {
        return baseDamage;
    }

}
