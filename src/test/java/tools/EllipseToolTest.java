package tools;

import javafx.scene.shape.Shape;
import newShape.EllipseAdapter;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;

import static org.junit.Assert.*;

/**
 * Classe di test per lo strumento EllipseTool.
 * Verifica la creazione di ellissi e i metodi relativi ai raggi.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class EllipseToolTest {

    private EllipseTool tool;

    /**
     * Inizializza l'istanza di EllipseTool prima di ogni test.
     * Imposta i valori di xStart e yStart tramite reflection,
     * poiché sono protetti nella superclasse Tool.
     */
    @Before
    public void setUp() {
        tool = new EllipseTool();

        try {
            // Ottiene i campi privati/protetti della superclasse Tool
            Field xStartField = tool.getClass().getSuperclass().getDeclaredField("xStart");
            Field yStartField = tool.getClass().getSuperclass().getDeclaredField("yStart");

            xStartField.setAccessible(true); // abilita accesso ai campi privati
            yStartField.setAccessible(true);

            // Imposta coordinate iniziali fisse per il centro dell'ellisse
            xStartField.set(tool, 100.0);
            yStartField.set(tool, 200.0);
        } catch (Exception e) {
            // Se qualcosa va storto nella reflection, fallisce il test
            fail("Errore nella configurazione iniziale con reflection: " + e.getMessage());
        }
    }

    /**
     * Testa il metodo setEndPoint() che genera un'ellisse
     * a partire dal centro definito (via reflection) e un punto finale.
     */
    @Test
    public void testSetEndPoint() {
        // Fornisce il punto opposto per determinare larghezza e altezza
        Shape shape = tool.setEndPoint(130, 240);

        // Verifica tipo della shape generata
        assertTrue(shape instanceof EllipseAdapter);

        EllipseAdapter ellipse = (EllipseAdapter) shape;

        // Centro non cambia, raggi calcolati come distanza da xStart/yStart
        assertEquals(100.0, ellipse.getCenterX(), 0.001);
        assertEquals(200.0, ellipse.getCenterY(), 0.001);
        assertEquals(30.0, ellipse.getRadiusX(), 0.001); // distanza in X
        assertEquals(40.0, ellipse.getRadiusY(), 0.001); // distanza in Y
    }

    /**
     * Verifica che i metodi setRadiusX/Y e getRadiusX/Y
     * funzionino correttamente per aggiornare e leggere i valori dei raggi.
     */
    @Test
    public void testRadiusSettersAndGetters() {
        // Imposta nuovi valori di raggio
        tool.setRadiusX(55.5);
        tool.setRadiusY(66.6);

        // Controlla che i valori impostati siano recuperabili
        assertEquals(55.5, tool.getRadiusX(), 0.001);
        assertEquals(66.6, tool.getRadiusY(), 0.001);
    }
}
