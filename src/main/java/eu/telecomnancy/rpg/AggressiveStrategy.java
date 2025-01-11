package eu.telecomnancy.rpg;

public class AggressiveStrategy implements Strategy {

    public int calculateDamageReceived(int baseDamage) {
        return baseDamage * 2;
    }
    
    public int calculateDamageDealt(int baseDamage) {
        return baseDamage * 2;
    }
}