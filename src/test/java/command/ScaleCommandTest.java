package command;

import newShape.RectangleAdapter;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Test per la classe ScaleCommand.
 * Verifica il comportamento di execute e undo con un RectangleAdapter.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ScaleCommandTest {

    private RectangleAdapter shape; // Dichiarata come RectangleAdapter
    private ScaleCommand scaleCommand;

    /**
     * Inizializza il test creando un oggetto RectangleAdapter e
     * un comando ScaleCommand che applicherà uno scaling del 200%.
     */
    @Before
    public void setUp() {
        shape = new RectangleAdapter(0, 0, 100, 50);
        scaleCommand = new ScaleCommand(2.0, shape); // shape è sia Shape che NewShape
    }

    /**
     * Verifica che l'esecuzione del comando modifichi correttamente
     * le dimensioni della forma, raddoppiandone larghezza e altezza.
     */
    @Test
    public void testExecute() {
        double originalWidth = shape.getWidth();
        double originalHeight = shape.getHeight();

        scaleCommand.execute();

        assertEquals(originalWidth * 2, shape.getWidth(), 0.001);
        assertEquals(originalHeight * 2, shape.getHeight(), 0.001);
    }

    /**
     * Verifica che l'operazione di undo ripristini le dimensioni originali
     * della forma dopo uno scaling eseguito precedentemente.
     */
    @Test
    public void testUndo() {
        double originalWidth = shape.getWidth();
        double originalHeight = shape.getHeight();

        scaleCommand.execute();
        // Ora la forma è scalata

        scaleCommand.undo();
        // Dopo undo, le dimensioni devono tornare come all'inizio
        assertEquals(originalWidth, shape.getWidth(), 0.001);
        assertEquals(originalHeight, shape.getHeight(), 0.001);
    }

}
