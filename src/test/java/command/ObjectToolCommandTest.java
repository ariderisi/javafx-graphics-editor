package command;

import javafx.scene.shape.Shape;
import newShape.RectangleAdapter;
import org.junit.Before;
import org.junit.Test;
import tools.ShapeTool;

import static org.junit.Assert.assertEquals;

/**
 * Test per la classe ObjectToolCommand.
 * Verifica il comportamento di execute() e undo() su uno ShapeTool.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ObjectToolCommandTest {

    private TestShapeTool tool;
    private Shape shape;
    private ObjectToolCommand command;

    /**
     * Implementazione di test per ShapeTool.
     * Registra l'ultima chiamata a setEndPoint().
     */
    private static class TestShapeTool extends ShapeTool {
        private double lastX, lastY;

        @Override
        public Shape setEndPoint(double x, double y) {
            this.lastX = x;
            this.lastY = y;
            return (Shape) shape; // restituisce la forma, come atteso dal metodo
        }

        public double getLastX() {
            return lastX;
        }

        public double getLastY() {
            return lastY;
        }
    }

    /**
     * Inizializza l'ambiente di test creando un tool personalizzato,
     * una forma RectangleAdapter e un comando ObjectToolCommand
     * con coordinate iniziali e finali.
     */
    @Before
    public void setUp() {
        tool = new TestShapeTool();

        // Usa RectangleAdapter, che implementa NewShape ed estende Shape
        shape = new RectangleAdapter(0, 0, 10, 10);

        // Crea il comando da testare
        command = new ObjectToolCommand(
                5.0, 5.0,   // coordinate iniziali
                20.0, 30.0, // coordinate finali
                tool,
                shape
        );
    }

    /**
     * Verifica che l'esecuzione del comando aggiorni il tool alle coordinate finali
     * e associ correttamente la forma specificata.
     */
    @Test
    public void testExecute() {
        command.execute();

        // Dopo execute, il tool deve aver ricevuto le coordinate finali
        assertEquals(20.0, tool.getLastX(), 0.001);
        assertEquals(30.0, tool.getLastY(), 0.001);

        // Deve essere stata impostata la shape corretta
        assertEquals(shape, tool.getShape());
    }

    /**
     * Verifica che l'operazione di undo riporti il tool alle coordinate iniziali,
     * annullando l'effetto dell'esecuzione.
     */
    @Test
    public void testUndo() {
        command.execute(); // porta il tool alle coordinate finali
        command.undo();    // dovrebbe riportare il tool alle coordinate iniziali

        // Dopo undo, il tool deve aver ricevuto le coordinate iniziali
        assertEquals(5.0, tool.getLastX(), 0.001);
        assertEquals(5.0, tool.getLastY(), 0.001);
    }
}
