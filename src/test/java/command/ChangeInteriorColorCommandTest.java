package command;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Classe di test per ChangeInteriorColorCommand.
 * Verifica che il colore di riempimento venga cambiato correttamente
 * e che possa essere ripristinato con undo().
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ChangeInteriorColorCommandTest {

    private Shape shape;
    private ChangeInteriorColorCommand command;

    @Before
    public void setUp() {
        // Inizializza una forma con riempimento iniziale rosso
        shape = new Rectangle(0, 0, 60, 40);
        shape.setFill(Color.RED);

        // Comando che cambierà il riempimento in verde
        command = new ChangeInteriorColorCommand(shape, Color.GREEN);
    }

    /**
     * Verifica che execute() imposti il nuovo colore di riempimento.
     */
    @Test
    public void testExecute() {
        command.execute();
        assertEquals(Color.GREEN, shape.getFill());
    }

    /**
     * Verifica che l'operazione di undo ripristini
     * il colore di riempimento precedente (rosso).
     */
    @Test
    public void testUndo() {
        command.execute();
        command.undo();
        assertEquals(Color.RED, shape.getFill());
    }

}

