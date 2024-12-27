package eu.telecomnancy.rpg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Collection;

import org.junit.jupiter.api.Test;

class TeamTest {

    @Test
    void testCreateTeam() {
        Collection<GameCharacter> listeVide = new ArrayList<GameCharacter>();
        Team team = new Team("test");
        assertEquals(0, team.size());
        assertEquals("test", team.getName());
        assertEquals(listeVide, team.getPlayers());
    }

    @Test void addCharacterToTeam() {
        Team team = new Team("test");
        Wizard character = new Wizard("test");
        team.addPlayer(character);
        assertEquals(1, team.size());
    }

    @Test void removeCharacterFromTeam() {
        Team team = new Team("test");
        Wizard character = new Wizard("harry");
        team.addPlayer(character);
        team.removePlayer("harry");
        assertEquals(0, team.size());
    }

    @Test void getCharacterFromTeam() {
        Team team = new Team("test");
        Wizard character = new Wizard("harry");
        team.addPlayer(character);
        assertEquals(character, team.getPlayer("harry"));
        team.removePlayer("harry");
        assertEquals(null, team.getPlayer("harry"));
    }

    @Test void containsCharacterFromTeam() {
        Team team = new Team("test");
        Wizard character = new Wizard("harry");
        team.addPlayer(character);
        assertEquals(true, team.containsPlayer("harry"));
        assertEquals(true, team.containsPlayer(character));
        team.removePlayer("harry");
        assertEquals(false, team.containsPlayer("harry"));
        assertEquals(false, team.containsPlayer(character));
    }

    @Test void testCloneTeam() {
        WarriorCreator warriorFactory = new WarriorCreator();
        WizardCreator wizardFactory = new WizardCreator();
        HealerCreator healerFactory = new HealerCreator();

        // Création persos via factories
        Warrior warrior = warriorFactory.createCharacter("ducky");
        Wizard wizard = wizardFactory.createCharacter("martinpecheur");
        Healer healer = healerFactory.createCharacter("craw");
        Team T = new Team("superéquipe");
        T.addPlayer(healer); 
        T.addPlayer(warrior);
        T.addPlayer(wizard);

        // cloner team via prototypes
        Team newTeam = T.clone();
        
        System.out.println("------ mandaloriens ");
        System.out.println(T);
        System.out.println("------ 501st");
        System.out.println(newTeam);
    }

    @Test void testTeamBuilder() {
        WarriorCreator warriorFactory = new WarriorCreator();
        WizardCreator wizardFactory = new WizardCreator();
        HealerCreator healerFactory = new HealerCreator();

        Warrior warrior = warriorFactory.createCharacter("ducky");
        Wizard wizard = wizardFactory.createCharacter("martinpecheur");
        Healer healer = healerFactory.createCharacter("craw");

        // Using the builder to create a team
        TeamBuilder teamB = new TeamBuilder("Avengers");
            teamB.addPlayer(warrior)
                .addPlayer(wizard)
                .addPlayer(healer);
        Team team = teamB.build();

        System.out.println("Team Name: " + team.getName());
        System.out.println("Players in the Team: ");
        for (GameCharacter player : team.getPlayers()) {
            System.out.println("- " + player.getName());
        }
    }
}