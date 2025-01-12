package eu.telecomnancy.rpg;

import java.util.ArrayList;
import java.util.Collection;



public class Team implements Prototype {

    private final String name;
    private Collection<GameCharacter> players;

    public Team(String name) {
        this.name = name;
        players = new ArrayList<GameCharacter>();
    }

    public String getName() {
        return name;
    }
    
    public Collection<GameCharacter> getPlayers() {
        return players;
    }
    public void addPlayer(GameCharacter player) {
        if (players.size() < GameConfiguration.getInstance().getMaxTeam()) {
            players.add(player);
        } else {
            throw new IllegalStateException("Team is full");
        }
    }

    public void removePlayer(GameCharacter player) {
        players.remove(player);
    }

    public void removePlayer(String name) {
        for (GameCharacter player : players) {
            if (player.getName().equals(name)) {
                players.remove(player);
                return;
            }
        }
    }

    public GameCharacter getPlayer(String name) {
        for (GameCharacter player : players) {
            if (player.getName().equals(name)) {
                return player;
            }
        }
        return null;
    }

    public boolean containsPlayer(String name) {
        for (GameCharacter player : players) {
            if (player.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsPlayer(GameCharacter player) {
        return players.contains(player);
    }

    public int size() {
        return players.size();
    }

    public String toString() {
        String str = "Team " + name + " with " + players.size() + " players";
        for (GameCharacter player : players) {
            str += "\n- " + player;
        }
        return str;
    }

    public Team clone() {
        Team newTeam = new Team(this.name) ;
        for (GameCharacter plyaer : players) {
            newTeam.addPlayer(plyaer.clone());
        }
        return newTeam;
    }
}
