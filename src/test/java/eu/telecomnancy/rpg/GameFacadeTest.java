package eu.telecomnancy.rpg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class GameFacadeTest {

    private GameFacade gameFacade;
    private Team teamA;
    private Team teamB;
    private GameCharacter mockCharacterA;
    private GameCharacter mockCharacterB;

    @BeforeEach
    void setUp() {
        gameFacade = new GameFacade();
        TeamBuilder teamBuilder = new TeamBuilder("LOTR");
        teamBuilder.addWizard("Gandalf");
        teamBuilder.addWizard("Aragorn");
        teamBuilder.addWarrior("Legolas");
        teamBuilder.addWarrior("Gimli");
        teamBuilder.addHealer("Frodo");

        teamA = teamBuilder.build();
        mockCharacterA = teamA.getPlayer("Gandalf");

        TeamBuilder teamBuilder2 = new TeamBuilder("Star Wars");
        teamBuilder2.addWizard("Yoda");
        teamBuilder2.addWizard("Luke");
        teamBuilder2.addWarrior("Leia");
        teamBuilder2.addWarrior("Han");
        teamBuilder2.addWarrior("Chewbacca");

        teamB = teamBuilder2.build();
        mockCharacterB = teamB.getPlayer("Yoda");

        // Mock teams
        teamA = mock(Team.class);
        teamB = mock(Team.class);

        // Mock characters
        mockCharacterA = mock(GameCharacter.class);
        mockCharacterB = mock(GameCharacter.class);

        // Configure mocked teams
        when(teamA.getName()).thenReturn("Team A");
        when(teamB.getName()).thenReturn("Team B");
        when(teamA.getPlayers()).thenReturn(Collections.singletonList(mockCharacterA));
        when(teamB.getPlayers()).thenReturn(Collections.singletonList(mockCharacterB));
    
    }

    @Test
    void addTeam_shouldAddTeam() {
        gameFacade.addTeam(teamA);
        verify(teamA, never()).getPlayers(); 
        assertTrue(gameFacade.getTeams().contains(teamA));
    }

    @Test
    void removeTeam_shouldRemoveTeam() {
        gameFacade.addTeam(teamA); 
        gameFacade.removeTeam(teamA); 

        verify(teamA, never()).getPlayers();
    }

    @Test
    void attack_shouldInvokeAttackOnCharacters() {
        gameFacade.addTeam(teamA);
        gameFacade.addTeam(teamB);

        gameFacade.attack(teamA, teamB);

        verify(mockCharacterA, times(1)).attack(mockCharacterB);
    }

    @Test
    void attack_shouldFailIfTeamNotInGame() {
        gameFacade.attack(teamA, teamB);

        verify(mockCharacterA, never()).attack(mockCharacterB);
    }

    @Test
    void heal_shouldInvokeHealVisitorOnAllCharacters() {
        gameFacade.addTeam(teamA);
        gameFacade.heal(teamA);
        
        verify(mockCharacterA, times(1)).accept(any(HealVisitor.class));
    }

    @Test
    void heal_shouldFailIfTeamNotInGame() {
        gameFacade.heal(teamA);

        verify(mockCharacterA, never()).accept(any(HealVisitor.class));
    }

    @Test
    void buff_shouldInvokeBuffVisitorOnAllCharacters() {
        gameFacade.addTeam(teamA);
        gameFacade.buff(teamA);

        verify(mockCharacterA, times(1)).accept(any(BuffVisitor.class));
    }

    @Test
    void buff_shouldFailIfTeamNotInGame() {
        gameFacade.buff(teamA);

        verify(mockCharacterA, never()).accept(any(BuffVisitor.class));
    }

    @Test
    void addDecorator() {
        GameCharacter invincibleWarrior2 = gameFacade.InvincibleCharacter(mockCharacterA);
        invincibleWarrior2.setHealth(-1);
        assertEquals(10, invincibleWarrior2.getHealth());

        GameCharacter warriorArmored = gameFacade.ArmoredCharacter(mockCharacterB, 8);
        int previousHealthW = warriorArmored.getHealth(); // 100 HP par défaut
        int supposedDamage = 10-8; // 10 dégats par defaut -8 d'armure
        Visitor damage = new DamageVisitor();
        warriorArmored.accept(damage);
        assertEquals(previousHealthW - supposedDamage, warriorArmored.getHealth()); 
    }

} 
