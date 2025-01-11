package eu.telecomnancy.rpg;

public interface Strategy {
    
    public int calculateDamageReceived(int baseDamage);
    public int calculateDamageDealt(int baseDamage);

}