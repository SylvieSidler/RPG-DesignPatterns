package eu.telecomnancy.rpg;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class CommandTests {

    private GameFacade gameFacade;
    private Team attacker;
    private Team defender;
    private GameCharacter character;
    private ArrayList<GameCharacter> players;

    @BeforeEach
    public void setUp() {
        gameFacade = new GameFacade();
        attacker = new Team("Attackers");
        defender = new Team("Defenders");
        character = new Warrior("TestCharacter");

        players = new ArrayList<>();
        defender.addPlayer(new Warrior("Defender1"));
        defender.addPlayer(new Warrior("Defender2"));
    }

    @Test
    public void testAttackCommandExecute() {
        AttackCommand attackCommand = new AttackCommand(gameFacade, attacker, defender);
        attackCommand.execute();

        for (GameCharacter player : defender.getPlayers()) {
            assertTrue(player.getHealth() < 100, "Player health should decrease after attack");
        }
    }

    @Test
    public void testAttackCommandUndo() {
        AttackCommand attackCommand = new AttackCommand(gameFacade, attacker, defender);
        attackCommand.execute();
        attackCommand.undo();

        ArrayList<GameCharacter> characters = (ArrayList<GameCharacter>) defender.getPlayers();
        for (GameCharacter character : characters) {
            assertEquals(100, character.getHealth(), "Player health should be restored to 100");
        }
    }

    @Test
    public void testBuffCommandExecute() {
        BuffCommand buffCommand = new BuffCommand(gameFacade, attacker);
        buffCommand.execute();

        // Assuming buff increases all characters' strength by a fixed value
        for (GameCharacter player : attacker.getPlayers()) {
            Warrior playerWarrior = (Warrior) player;
            assertTrue(playerWarrior.getStrength() > 0, "Player strength should increase after buff");
        }
    }

    @Test
    public void testArmoredCommandExecute() {
        ArmoredCommand armoredCommand = new ArmoredCommand(gameFacade, character, 50);
        armoredCommand.execute();

        assertEquals(50, armoredCommand.getArmor(), "Character armor should be set to 50");
    }

    @Test
    public void testHealCommandExecute() {
        HealCommand healCommand = new HealCommand(gameFacade, defender);
        defender.getPlayers().forEach(player -> player.setHealth(50));
        healCommand.execute();

        for (GameCharacter player : defender.getPlayers()) {
            assertTrue(player.getHealth() > 50, "Player health should increase after heal");
        }
    }


}
