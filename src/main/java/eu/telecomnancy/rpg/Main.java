package eu.telecomnancy.rpg;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Création de la facade du jeu
        GameFacade gameFacade = new GameFacade();

        // Création du builder de team
        TeamBuilder teamBuilder = new TeamBuilder("LOTR");

        // Ajouter des personnages aux équipes
        teamBuilder.addPlayer(new Wizard("Gandalf"));
        teamBuilder.addPlayer(new Warrior("Aragorn"));
        teamBuilder.addPlayer(new Warrior("Legolas"));
        teamBuilder.addPlayer(new Warrior("Gimli"));
        teamBuilder.addPlayer(new Healer("Frodo"));
        Team teamA = teamBuilder.build();
        gameFacade.addTeam(teamA);


        teamBuilder = new TeamBuilder("Star Wars"); // Reset du builder
        teamBuilder.addPlayer(new Wizard("Yoda"));
        teamBuilder.addPlayer(new Wizard("Luke"));
        teamBuilder.addPlayer(new Warrior("Leia"));
        teamBuilder.addPlayer(new Healer("R2D2"));
        Team teamB = teamBuilder.build();
        gameFacade.addTeam(teamB);

        // Buff Team A
        gameFacade.buff(teamA);
        // Team A attaque Team B
        gameFacade.attack(teamA, teamB);
        // Soigner Team B
        gameFacade.heal(teamB);


        // Créer un invoker
        GameInvoker invoker = new GameInvoker();

        teamBuilder = new TeamBuilder("Marvel");
        teamBuilder.addPlayer(new Wizard("Doctor Strange"));
        teamBuilder.addPlayer(new Wizard("Scarlet Witch"));
        teamBuilder.addPlayer(new Warrior("IronMan"));
        teamBuilder.addPlayer(new Warrior("Captain America"));
        Team teamC = teamBuilder.build();
        teamBuilder = new TeamBuilder("DC");
        teamBuilder.addPlayer(new Wizard("Zatanna"));
        teamBuilder.addPlayer(new Wizard("Doctor Fate"));
        teamBuilder.addPlayer(new Warrior("Batman"));
        teamBuilder.addPlayer(new Warrior("Superman"));
        Team teamD = teamBuilder.build();

        // Ajouter des équipes via des commandes
        invoker.executeCommand(new AddTeamCommand(gameFacade, teamC));
        invoker.executeCommand(new AddTeamCommand(gameFacade, teamD));

        // Faire attaquer Team A sur Team B
        invoker.executeCommand(new AttackCommand(gameFacade, teamC, teamD));

        // Soigner Team B
        invoker.executeCommand(new HealCommand(gameFacade, teamB));
        ArrayList<GameCharacter> teamBPlayers = (ArrayList<GameCharacter>) teamB.getPlayers();
        invoker.executeCommand(new InvincibleCommand(gameFacade, teamBPlayers.get(0)));

        // Annuler la dernière commande (si applicable)
        invoker.undoLastCommand();
    }
}