package eu.telecomnancy.rpg;

import java.util.ArrayList;

public class AttackCommand implements Command {
    private GameFacade gameFacade;
    private Team attacker;
    private Team defender;
    private ArrayList<Integer> healths;

    public AttackCommand(GameFacade gameFacade, Team attacker, Team defender) {
        this.gameFacade = gameFacade;
        this.attacker = attacker;
        this.defender = defender;
    }

    @Override
    public void execute() {
        ArrayList<Integer> healths = new ArrayList<>();
        ArrayList<GameCharacter> characters = (ArrayList<GameCharacter>) defender.getPlayers();
        for (GameCharacter character : characters) {
            healths.add(character.getHealth());
        }
        gameFacade.attack(attacker, defender);
    }

    @Override
    public void undo() {
        ArrayList<GameCharacter> characters = (ArrayList<GameCharacter>) defender.getPlayers();
        for ( int i=0; i<characters.size(); i++) {
            GameCharacter character = characters.get(i);
            character.setHealth(healths.get(i));
        }
        System.out.println("Undo not supported for AttackCommand");
    }
}