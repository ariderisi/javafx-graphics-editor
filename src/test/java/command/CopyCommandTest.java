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
 * Test per CopyCommand usando EllipseAdapter duplicabile.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class CopyCommandTest {

    private Box clipboard;
    private CopyCommand command;

    /**
     * Inizializza l'ambiente di test creando una clipboard e due forme (una vecchia e una nuova)
     * da usare nei test di copia e undo.
     */
    @Before
    public void setUp() {
        clipboard = new Box(new Group());

        // Usa forme duplicabili (EllipseAdapter supporta clone/stretch)
        Shape oldShape = new EllipseAdapter(50, 50, 20, 20, Color.RED, Color.BLACK, 1);
        clipboard.copy(oldShape);

        Shape newShape = new EllipseAdapter(100, 100, 50, 30, Color.GREEN, Color.BLUE, 2);
        command = new CopyCommand(clipboard, newShape);
    }

    /**
     * Verifica che l'esecuzione del comando copi correttamente la nuova forma
     * all'interno della clipboard, controllando tutti i parametri geometrici.
     */
    @Test
    public void testExecute() {
        command.execute();
        Shape copied = clipboard.getCopiedShape();

        assertNotNull("La shape copiata non dovrebbe essere null", copied);
        assertTrue(copied instanceof EllipseAdapter);

        EllipseAdapter e = (EllipseAdapter) copied;
        assertEquals(100.0, e.getCenterX(), 0.001);
        assertEquals(100.0, e.getCenterY(), 0.001);
        assertEquals(50.0, e.getRadiusX(), 0.001);
        assertEquals(30.0, e.getRadiusY(), 0.001);
    }

    /**
     * Verifica che l'operazione di undo ripristini correttamente la forma precedentemente
     * copiata, ripristinando i parametri originali della forma vecchia.
     */
    @Test
    public void testUndo() {
        command.execute(); // Copia la nuova forma
        command.undo();    // Dovrebbe ripristinare la vecchia forma

        Shape copied = clipboard.getCopiedShape();
        assertNotNull("La shape copiata non dovrebbe essere null", copied);
        assertTrue(copied instanceof EllipseAdapter);

        EllipseAdapter e = (EllipseAdapter) copied;
        // Verifica che i parametri corrispondano alla oldShape
        assertEquals(50.0, e.getCenterX(), 0.001);
        assertEquals(50.0, e.getCenterY(), 0.001);
        assertEquals(20.0, e.getRadiusX(), 0.001);
        assertEquals(20.0, e.getRadiusY(), 0.001);
    }

}
