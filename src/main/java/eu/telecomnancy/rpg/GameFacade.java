package eu.telecomnancy.rpg;

import java.util.ArrayList;

public class GameFacade {
    private ArrayList<Team> teams = new ArrayList<>();

    public void addTeam(Team team) {
        teams.add(team);
        System.out.println("Team " + team.getName() + " added.");
    }

    public void removeTeam(Team team) {
        teams.remove(team);
        System.out.println("Team " + team.getName() + " removed.");
    }
    public ArrayList<Team> getTeams() {
        return teams;
    }

    public void attack(Team attacker, Team defender) {
        // chaque personnage de l'équipe attaquante attaque chaque personnage de l'équipe défendante
        if (teams.contains(attacker) && teams.contains(defender)) {
            System.out.println("Team " + attacker.getName() + " attacks " + defender.getName() + "!");
            for (GameCharacter characterAttacking : attacker.getPlayers()) {
                for (GameCharacter characterDefending : defender.getPlayers()) {
                    characterAttacking.attack(characterDefending); 
                }
            }
        } else {
            System.out.println("One or both teams are not part of the game.");
        }
    }

    public void heal(Team team) {
        if (teams.contains(team)) {
            System.out.println("Team " + team.getName() + " is healed!");
            for (GameCharacter character : team.getPlayers()) {
                HealVisitor heal = new HealVisitor();
                character.accept(heal);
            }
        }
    }

    public void buff(Team team) {
        if (teams.contains(team)) {
            System.out.println("Team " + team.getName() + " is buffed!");
            for (GameCharacter character : team.getPlayers()) {
                BuffVisitor buff = new BuffVisitor();
                character.accept(buff);
            }
        }
    }

    public GameCharacter invincibleCharacter(GameCharacter character) {
        GameCharacter invincibleCharacter = new InvincibleDecorator(character);
        for (Team team : teams) {
            if (team.containsPlayer(character.getName())) {
                team.removePlayer(character);
                team.addPlayer(invincibleCharacter);
            }
        }
        System.out.println("Character " + character.getName() + " is now invincible.");
        return invincibleCharacter;
    }

    public GameCharacter armoredCharacter(GameCharacter character, int damageReduction) {
        GameCharacter armored = new ArmoredDecorator(character, damageReduction);
        for (Team team : teams) {
            if (team.containsPlayer(character.getName())) {
                team.removePlayer(character);
                team.addPlayer(armored);
            }
        }        
        System.out.println("Character " + character.getName() + " is now armored.");
        return armored;
    }

}
