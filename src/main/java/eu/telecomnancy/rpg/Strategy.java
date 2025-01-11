package eu.telecomnancy.rpg;

public interface Strategy {
    
    public void executeDamage(GameCharacter attacker, GameCharacter target);
    public int calculateDamageReceived(int baseDamage);
    public int calculateDamageDealt(int baseDamage);

}