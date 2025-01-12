package eu.telecomnancy.rpg;

import java.util.ArrayList;
import java.util.Collection;

public class TeamBuilder {
    private String name;
    private Collection<GameCharacter> players;

    public TeamBuilder(String name) {
        this.name = name;
        players = new ArrayList<GameCharacter>();
    }

    public TeamBuilder addPlayer(GameCharacter player) {
        if (players.size() < GameConfiguration.getInstance().getMaxTeam()) {
            if (containsPlayer(name)) {
                throw new IllegalStateException("Player already in team");
            } else {
                players.add(player);
            }
        } else {
            throw new IllegalStateException("Team is full");
        }
        return this;
    }

    public void addWarrior(String name) {
        WarriorCreator playerC = new WarriorCreator();
        Warrior player = playerC.createCharacter(name);
        if (players.size() < GameConfiguration.getInstance().getMaxTeam()) {
            if (containsPlayer(name)) {
                throw new IllegalStateException("Player already in team");
            } else {
                players.add(player);
            }
        } else {
            throw new IllegalStateException("Team is full");
        }
    }

    public void addWizard(String name) {
        WizardCreator playerC = new WizardCreator();
        Wizard player = playerC.createCharacter(name);
        if (players.size() < GameConfiguration.getInstance().getMaxTeam()) {
            if (containsPlayer(name)) {
                throw new IllegalStateException("Player already in team");
            } else {
                players.add(player);
            }
        } else {
            throw new IllegalStateException("Team is full");
        }
    }

    public void addHealer(String name) {
        HealerCreator playerC = new HealerCreator();
        Healer player = playerC.createCharacter(name);
        if (players.size() < GameConfiguration.getInstance().getMaxTeam()) {
            if (containsPlayer(name)) {
                throw new IllegalStateException("Player already in team");
            } else {
                players.add(player);
            }
        } else {
            throw new IllegalStateException("Team is full");
        }
    }

    public boolean containsPlayer(String name) {
        for (GameCharacter player : players) {
            if (player.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // Build and return the final Team object
    public Team build() {
        Team team = new Team(name);
        for (GameCharacter player : players) {
            team.addPlayer(player);
        }
        return team;
    }
    
}
