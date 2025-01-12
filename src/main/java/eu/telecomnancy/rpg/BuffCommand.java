package eu.telecomnancy.rpg;

import java.util.ArrayList;

public class BuffCommand implements Command {
    private GameFacade gameFacade;
    private Team team;

    public BuffCommand(GameFacade gameFacade, Team team) {
        this.gameFacade = gameFacade;
        this.team = team;
    }

    @Override
    public void execute() {
        gameFacade.buff(team);
    }

    @Override
    public void undo() {
        System.out.println("Undo not supported for BuffCommand");
    }
}