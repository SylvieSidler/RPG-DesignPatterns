package eu.telecomnancy.rpg;

import java.util.ArrayList;
import java.util.Collection;

public class TeamBuilder {
    protected Team team;
    private String name;
    private Collection<GameCharacter> players;

    public TeamBuilder(String name) {
        this.name = name;
        players = new ArrayList<GameCharacter>();
    }

    public TeamBuilder addPlayer(GameCharacter player) {
        if (players.size() < GameConfiguration.getInstance().getMaxTeam()) {
            players.add(player);
        } else {
            throw new IllegalStateException("Team is full");
        }
        return this;
    }

    // Build and return the final Team object
    public Team build() {
        if (name == null || name.isEmpty()) {
            throw new IllegalStateException("Team must have a name");
        }

        Team team = new Team(name);
        for (GameCharacter player : players) {
            team.addPlayer(player);
        }
        return team;
    }
    
}
