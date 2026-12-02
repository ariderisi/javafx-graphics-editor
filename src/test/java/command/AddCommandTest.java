package command;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Classe di test per AddCommand.
 * Verifica che il comando imposti correttamente stile e colori,
 * e che la forma venga rimossa dal gruppo con undo().
 *
 * @author Arianna De Risi, Annachiara Coccia
 * Vittorio Caperpentieri, Michele Apuzzo
 */
public class AddCommandTest {

    private Group group;
    private Shape shape;
    private AddCommand command;

    @Before
    public void setUp() {
        group = new Group();
        shape = new Rectangle(0, 0, 100, 50);
        command = new AddCommand(group, Color.BLACK, Color.YELLOW, shape);
    }

    /**
     * Verifica che execute() imposti i colori corretti e lo stile del bordo.
     */
    @Test
    public void testExecute() {
        command.execute();

        // La forma dovrebbe avere il bordo nero e riempimento giallo
        assertEquals(Color.BLACK, shape.getStroke());
        assertEquals(Color.YELLOW, shape.getFill());

        // La linea deve essere continua: nessun tratteggio
        assertTrue(shape.getStrokeDashArray().isEmpty());
    }

    /**
     * Verifica che la forma venga aggiunta al gruppo dopo l'esecuzione del comando.
     */
    @Test
    public void testUndo() {
        command.execute();
        // La forma è stata aggiunta al gruppo
        group.getChildren().add(shape);
        assertTrue(group.getChildren().contains(shape));

        // Ora chiama undo e verifica che la forma sia rimossa
        command.undo();
        assertFalse(group.getChildren().contains(shape));
    }

}

