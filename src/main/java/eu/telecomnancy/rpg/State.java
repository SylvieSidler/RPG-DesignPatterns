package eu.telecomnancy.rpg;

public interface State {
    void onEnterState();
    void onUpdate();
    void onTryToMove();
    void onAttack(GameCharacter target);
    
}
