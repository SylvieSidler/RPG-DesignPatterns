package eu.telecomnancy.rpg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class CommandTest {
    private GameFacade mockGameFacade;
    private Team mockTeamA;
    private Team mockTeamB;
    private GameCharacter mockCharacter;

    @BeforeEach
    public void setUp() {
        mockGameFacade = mock(GameFacade.class); // Mock de la facade
        mockTeamA = mock(Team.class);           // Mock de Team A
        mockTeamB = mock(Team.class);           // Mock de Team B
        mockCharacter = mock(GameCharacter.class); // Mock de GameCharacter
    }

    @Test
    public void testAddTeamCommand() {
        AddTeamCommand addTeamCommand = new AddTeamCommand(mockGameFacade, mockTeamA);

        // Exécute la commande
        addTeamCommand.execute();
        verify(mockGameFacade, times(1)).addTeam(mockTeamA);
        assertTrue(mockGameFacade.getTeams().contains(mockTeamA));
        // Annule la commande
        addTeamCommand.undo();
        verify(mockGameFacade, times(1)).removeTeam(mockTeamA);
        assertTrue(mockGameFacade.getTeams().isEmpty());
    }

    @Test
    public void testAttackCommand() {
        // Crée une instance de la commande
        AttackCommand attackCommand = new AttackCommand(mockGameFacade, mockTeamA, mockTeamB);

        // Exécute la commande
        attackCommand.execute();
        verify(mockGameFacade, times(1)).attack(mockTeamA, mockTeamB);

        attackCommand.undo();
        verifyNoMoreInteractions(mockGameFacade);
    }
    @Test
    public void testHealCommand() {
        HealCommand healCommand = new HealCommand(mockGameFacade, mockTeamA);

        healCommand.execute();

        verify(mockGameFacade, times(1)).heal(mockTeamA);

        healCommand.undo();
        verifyNoMoreInteractions(mockGameFacade);
    }
    @Test
    public void testBuffCommand() {
        BuffCommand buffCommand = new BuffCommand(mockGameFacade, mockTeamA);

        buffCommand.execute();
        verify(mockGameFacade, times(1)).buff(mockTeamA);
        
        buffCommand.undo();
        verifyNoMoreInteractions(mockGameFacade);
    }
    @Test
    public void testInvincibleCommand() {
        GameCharacter mo = mock(GameCharacter.class);
        InvincibleCommand invincibleCommand = new InvincibleCommand(mockGameFacade, mo);

        invincibleCommand.execute();

        verify(mockGameFacade, times(1)).invincibleCharacter(mo);

        invincibleCommand.undo();
        verifyNoMoreInteractions(mockGameFacade);
    }
    @Test
    public void testArmoredCommand() {
        int damageReduction = 6;
        GameCharacter mo = mock(GameCharacter.class);
        ArmoredCommand armoredCommand = new ArmoredCommand(mockGameFacade, mo, damageReduction);

        armoredCommand.execute();
        verify(mockGameFacade, times(1)).armoredCharacter(mo, damageReduction);

        armoredCommand.undo();
        verifyNoMoreInteractions(mockGameFacade);
    }
}
