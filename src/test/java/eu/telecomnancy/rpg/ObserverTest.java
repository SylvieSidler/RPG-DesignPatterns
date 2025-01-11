package eu.telecomnancy.rpg;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class ObserverTest {
    private static Warrior warrior;
    private static LevelUpObserver levelUpObserver;
    private static DeathObserver deathObserver;

    @BeforeAll
    public static void setUp() {
        WarriorCreator warriorFactory = new WarriorCreator();
        warrior = warriorFactory.createCharacter("ducky");
        deathObserver = new DeathObserver(warrior);
        levelUpObserver = new LevelUpObserver(warrior);
    }

    @Test
    public void testAddObserver() {
        warrior.addObserver(levelUpObserver);
        warrior.addObserver(deathObserver);
        assertTrue(warrior.getObservers().contains(deathObserver), "Observer should be added to the list");
        assertTrue(warrior.getObservers().contains(levelUpObserver), "Observer should be added to the list");
    }
    @Test
    public void testRemoveObserver() {
        warrior.addObserver(levelUpObserver);
        warrior.addObserver(deathObserver);
        warrior.removeObserver(levelUpObserver);
        assertTrue(warrior.getObservers().contains(deathObserver), "Observer should be removed from the list");
        assertFalse(warrior.getObservers().contains(levelUpObserver), "Observer should be removed from the list");
    }
    @Test
    public void testNotifyObserversEmpty() {
        // Appeler notifyObservers sans observer
        assertDoesNotThrow(() -> warrior.notifyObservers(), "notifyObservers should not throw an exception if the list is empty");
    }
    @Test
    public void testRemoveObserverNotInList() {
        warrior.addObserver(levelUpObserver);
        warrior.removeObserver(deathObserver);
        assertTrue(warrior.getObservers().contains(levelUpObserver), "Removing an observer not in the list should not affect other observers");
    }
    @Test
    public void testNotifyObserverAfterRemoval() {
        deathObserver = mock(DeathObserver.class);
        levelUpObserver = mock(LevelUpObserver.class);
        warrior.addObserver(levelUpObserver);
        warrior.addObserver(deathObserver);
        warrior.removeObserver(levelUpObserver);
        warrior.notifyObservers();
        verify(deathObserver, times(1)).update();
        verify(levelUpObserver, times(0)).update();
    }
    @Test
    public void testObserverDeath() {
        warrior.addObserver(levelUpObserver);
        warrior.addObserver(deathObserver);
        warrior.setHealth(0);
        assertTrue(deathObserver.getDied());
    }
    @Test
    public void testObserverLevelUp() {
        warrior.addObserver(levelUpObserver);
        warrior.addObserver(deathObserver);
        warrior.setLevel(5);
        assertTrue(levelUpObserver.getLeveledUp());
    }
}