package eu.telecomnancy.rpg;

public class AttackCommand implements Command {
    private GameFacade gameFacade;
    private Team attacker;
    private Team defender;

    public AttackCommand(GameFacade gameFacade, Team attacker, Team defender) {
        this.gameFacade = gameFacade;
        this.attacker = attacker;
        this.defender = defender;
    }

    @Override
    public void execute() {
        gameFacade.attack(attacker, defender);
    }

    @Override
    public void undo() {
        System.out.println("Undo not supported for AttackCommand");
    }
}