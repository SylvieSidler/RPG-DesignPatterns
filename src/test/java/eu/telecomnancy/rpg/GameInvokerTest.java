package eu.telecomnancy.rpg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

public class GameInvokerTest {
    private GameInvoker gameInvoker;
    private Command mockCommand;

    @BeforeEach
    public void setUp() {
        gameInvoker = new GameInvoker();
        mockCommand = mock(Command.class); // Crée un mock pour la commande
    }

    @Test
    public void testExecuteCommand() {
        // Exécute la commande
        gameInvoker.executeCommand(mockCommand);

        // Vérifie que la méthode execute() du mock a été appelée une fois
        verify(mockCommand, times(1)).execute();
    }

    @Test
    public void testUndoLastCommand() {
        // Ajoute une commande dans l'historique
        gameInvoker.executeCommand(mockCommand);

        // Annule la dernière commande
        gameInvoker.undoLastCommand();

        // Vérifie que la méthode undo() du mock a été appelée une fois
        verify(mockCommand, times(1)).undo();
    }

    @Test
    public void testUndoWithoutCommand() {
        // Annule une commande sans avoir exécuté quoi que ce soit
        gameInvoker.undoLastCommand();

        // Vérifie que la méthode undo() n'est jamais appelée
        verify(mockCommand, times(0)).undo();
    }
}
