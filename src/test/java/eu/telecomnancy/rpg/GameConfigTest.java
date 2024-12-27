package eu.telecomnancy.rpg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class GameConfigTest {
    @Test
    void testCreateGConfig() {
        GameConfiguration gconfig = GameConfiguration.getInstance();
        assertEquals(0, GameConfiguration.getInstance().getDifficulty());
        assertEquals(2, GameConfiguration.getInstance().getMaxTeam());
        GameConfiguration gconfig2 = GameConfiguration.getInstance();
        assertEquals(0, gconfig.getDifficulty());
        assertEquals(0, gconfig2.getDifficulty());
    }
    
}
