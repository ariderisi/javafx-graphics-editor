package tools;

import javafx.scene.shape.Shape;
import newShape.LineAdapter;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;

import static org.junit.Assert.*;

/**
 * Classe di test per lo strumento SegmentTool.
 * Verifica la creazione di segmenti corretti a partire
 * da coordinate iniziali e finali.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class SegmentToolTest {

    private SegmentTool tool;

    /**
     * Inizializza un'istanza di SegmentTool prima di ogni test
     * e imposta le coordinate iniziali tramite reflection.
     */
    @Before
    public void setUp() {
        tool = new SegmentTool();

        try {
            // Accede a xStart e yStart (protetti nella superclasse Tool)
            Field xStartField = tool.getClass().getSuperclass().getDeclaredField("xStart");
            Field yStartField = tool.getClass().getSuperclass().getDeclaredField("yStart");

            xStartField.setAccessible(true);
            yStartField.setAccessible(true);

            // Imposta coordinate iniziali (inizio del segmento)
            xStartField.set(tool, 50.0);  // x iniziale
            yStartField.set(tool, 100.0); // y iniziale
        } catch (Exception e) {
            // Se la reflection fallisce, interrompe il test
            fail("Errore nella configurazione iniziale con reflection: " + e.getMessage());
        }
    }

    /**
     * Testa la creazione di un segmento quando il punto finale
     * è diverso da quello iniziale.
     */
    @Test
    public void testSetEndPointCreatesCorrectLine() {
        // Coordinate finali del segmento
        Shape shape = tool.setEndPoint(150, 200);

        // Verifica che l'oggetto restituito sia un LineAdapter
        assertTrue(shape instanceof LineAdapter);

        LineAdapter line = (LineAdapter) shape;

        // Verifica coordinate iniziali e finali corrette
        assertEquals(50.0, line.getStartX(), 0.001);   // x iniziale
        assertEquals(100.0, line.getStartY(), 0.001);  // y iniziale
        assertEquals(150.0, line.getEndX(), 0.001);    // x finale
        assertEquals(200.0, line.getEndY(), 0.001);    // y finale
    }

    /**
     * Testa la creazione di un segmento a lunghezza nulla,
     * dove punto iniziale e finale coincidono.
     */
    @Test
    public void testSetEndPointCreatesZeroLengthLine() {
        // Punto finale uguale a quello iniziale
        Shape shape = tool.setEndPoint(50, 100);

        assertTrue(shape instanceof LineAdapter);

        LineAdapter line = (LineAdapter) shape;

        // Tutte le coordinate devono coincidere
        assertEquals(50.0, line.getStartX(), 0.001);
        assertEquals(100.0, line.getStartY(), 0.001);
        assertEquals(50.0, line.getEndX(), 0.001);
        assertEquals(100.0, line.getEndY(), 0.001);
    }
}
