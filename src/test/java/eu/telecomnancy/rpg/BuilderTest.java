package eu.telecomnancy.rpg;

import org.junit.jupiter.api.Test;

public class BuilderTest {

    @Test 
    public void testTeamBuilder() {
        WarriorCreator warriorFactory = new WarriorCreator();
        WizardCreator wizardFactory = new WizardCreator();
        HealerCreator healerFactory = new HealerCreator();

        Warrior warrior = warriorFactory.createCharacter("CaptainAmerica");
        Wizard wizard = wizardFactory.createCharacter("IronMan");
        Healer healer = healerFactory.createCharacter("Thor");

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

    @Test 
    public void testTeamBuilder2() {

        // Using the builder to create a team
        TeamBuilder teamB = new TeamBuilder("Avengers");
        teamB.addHealer("ScarletWitch");
        teamB.addWarrior("Hulk");
        teamB.addWizard("DoctorStrange");
        Team team = teamB.build();

        assert(team.getName().equals("Avengers"));
        assert(team.getPlayers().size() == 3);
        assert(team.containsPlayer("ScarletWitch"));
        assert(team.containsPlayer("Hulk"));
        assert(team.containsPlayer("DoctorStrange"));
    }
}