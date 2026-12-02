package command;

import functionality.Box;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;
import newShape.EllipseAdapter;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Test per la classe CutCommand, usando EllipseAdapter e Box reale.
 *
 * @author Arianna De Risi, Annachiara Coccia
 * Vittorio Caperpentieri, Michele Apuzzo
 */
public class CutCommandTest {

    private Box clipboard;
    private Group group;
    private Shape shape;
    private CutCommand command;

    /**
     * Inizializza il test creando un gruppo, una clipboard e una forma EllipseAdapter
     * da tagliare. La forma viene aggiunta al gruppo e il comando viene preparato.
     */
    @Before
    public void setUp() {
        group = new Group();
        clipboard = new Box(group); // Passa il Group al Box

        // Forma da tagliare
        shape = new EllipseAdapter(80, 80, 30, 20, Color.BLUE, Color.YELLOW, 1);
        group.getChildren().add(shape); // Inserita nel gruppo

        command = new CutCommand(clipboard, shape);
    }

    /**
     * Verifica che la forma venga copiata e rimossa dal gruppo dopo il taglio.
     */
    @Test
    public void testExecute() {
        command.execute();

        // Deve essere copiata nella clipboard
        Shape copied = clipboard.getCopiedShape();
        assertNotNull("La forma tagliata deve essere copiata", copied);
        assertTrue(copied instanceof EllipseAdapter);

        // Deve essere rimossa dal gruppo
        assertFalse("La forma deve essere rimossa dal gruppo", group.getChildren().contains(shape));
    }

    /**
     * Verifica che l'operazione di undo del comando Cut mantenga correttamente
     * la forma nella clipboard dopo il ripristino.
     */
    @Test
    public void testUndo() {
        command.execute(); // Taglia la forma (rimossa dal gruppo)
        command.undo();    // Dovrebbe ripristinare la forma nella clipboard

        Shape copied = clipboard.getCopiedShape();
        assertNotNull("La forma deve essere presente nella clipboard dopo undo", copied);
        assertTrue("La forma nella clipboard deve essere un EllipseAdapter", copied instanceof EllipseAdapter);
    }

}
