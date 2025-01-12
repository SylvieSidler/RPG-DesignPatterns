package eu.telecomnancy.rpg;

public class AddTeamCommand implements Command {
    private GameFacade gameFacade;
    private Team team;

    public AddTeamCommand(GameFacade gameFacade, Team team) {
        this.gameFacade = gameFacade;
        this.team = team;
    }

    @Override
    public void execute() {
        gameFacade.addTeam(team);
    }

    @Override
    public void undo() {
        gameFacade.removeTeam(team);
    }

}