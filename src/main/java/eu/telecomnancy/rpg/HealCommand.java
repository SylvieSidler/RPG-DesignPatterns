package eu.telecomnancy.rpg;

public class HealCommand implements Command {
    private GameFacade gameFacade;
    private Team team;

    public HealCommand(GameFacade gameFacade, Team team) {
        this.gameFacade = gameFacade;
        this.team = team;
    }

    @Override
    public void execute() {
        gameFacade.heal(team);
    }

    @Override
    public void undo() {
        System.out.println("Undo not supported for HealCommand");
    }
}