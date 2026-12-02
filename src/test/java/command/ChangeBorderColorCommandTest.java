package command;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Classe di test per ChangeBorderColorCommand.
 * Verifica che il colore del bordo venga aggiornato correttamente
 * e che possa essere annullato tramite undo().
 *
 * @author Arianna De Risi, Annachiara Coccia
 * Vittorio Caperpentieri, Michele Apuzzo
 */
public class ChangeBorderColorCommandTest {

    private Shape shape;
    private ChangeBorderColorCommand command;

    @Before
    public void setUp() {
        // Forma iniziale con bordo rosso
        shape = new Rectangle(0, 0, 50, 50);
        shape.setStroke(Color.RED);

        // Comando per cambiare il bordo in blu
        command = new ChangeBorderColorCommand(shape, Color.BLUE);
    }

    /**
     * Testa che execute() imposti il nuovo colore del bordo.
     */
    @Test
    public void testExecute() {
        command.execute();
        assertEquals(Color.BLUE, shape.getStroke());
    }

    /**
     * Testa che undo() ripristini il vecchio colore del bordo.
     */
    @Test
    public void testUndo() {
        command.execute(); // Cambia il bordo in blu
        command.undo();    // Dovrebbe tornare rosso
        assertEquals(Color.RED, shape.getStroke());
    }

}
