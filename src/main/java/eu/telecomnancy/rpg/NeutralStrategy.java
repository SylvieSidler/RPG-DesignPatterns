package eu.telecomnancy.rpg;

public class NeutralStrategy implements Strategy {

    public int calculateDamageReceived(int baseDamage) {
        return baseDamage;
    }

    public int calculateDamageDealt(int baseDamage) {
        return baseDamage;
    }

}
