package tools;

import javafx.scene.shape.Shape;
import newShape.RectangleAdapter;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;

import static org.junit.Assert.*;

/**
 * Classe di test per lo strumento RectangleTool.
 * Verifica la corretta generazione di rettangoli
 * e l'utilizzo dei metodi di accesso (getter/setter).
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class RectangleToolTest {

    private RectangleTool tool;

    @Before
    public void setUp() {
        tool = new RectangleTool();

        try {
            // Usa reflection per impostare xStart e yStart (protetti nella superclasse Tool)
            Field xStartField = tool.getClass().getSuperclass().getDeclaredField("xStart");
            Field yStartField = tool.getClass().getSuperclass().getDeclaredField("yStart");

            // Abilita l'accesso ai campi privati
            xStartField.setAccessible(true);
            yStartField.setAccessible(true);

            // Imposta coordinate iniziali del rettangolo
            xStartField.set(tool, 50.0);  // x iniziale
            yStartField.set(tool, 100.0); // y iniziale
        } catch (Exception e) {
            // Se fallisce la reflection, interrompe il test
            fail("Errore nella configurazione iniziale: " + e.getMessage());
        }
    }

    /**
     * Verifica che il metodo setEndPoint() generi un rettangolo corretto
     * con larghezza e altezza basate sulla differenza da xStart e yStart.
     */
    @Test
    public void testSetEndPointCreatesCorrectRectangle() {
        // Punto finale per determinare dimensioni: (100, 150)
        Shape shape = tool.setEndPoint(100, 150);

        // Verifica che venga creato un RectangleAdapter
        assertTrue(shape instanceof RectangleAdapter);

        RectangleAdapter rect = (RectangleAdapter) shape;

        // Verifica coordinate iniziali e dimensioni (dx = 50, dy = 50)
        assertEquals(50.0, rect.getX(), 0.001);       // x iniziale
        assertEquals(100.0, rect.getY(), 0.001);      // y iniziale
        assertEquals(50.0, rect.getWidth(), 0.001);   // larghezza
        assertEquals(50.0, rect.getHeight(), 0.001);  // altezza
    }

    /**
     * Verifica che i metodi setWidth/setHeight e getWidth/getHeight
     * gestiscano correttamente i valori assegnati.
     */
    @Test
    public void testDimensionSettersAndGetters() {
        // Imposta dimensioni personalizzate
        tool.setHeight(80.0);
        tool.setWidth(120.0);

        // Verifica che i getter restituiscano i valori corretti
        assertEquals(80.0, tool.getHeight(), 0.001);
        assertEquals(120.0, tool.getWidth(), 0.001);
    }
}
