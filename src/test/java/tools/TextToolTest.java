package tools;

import javafx.scene.shape.Shape;
import newShape.TextAdapter;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe di test per lo strumento TextTool.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class TextToolTest {

    private TextTool textTool;

    /**
     * Inizializza un oggetto TextTool prima di ogni test.
     */
    @Before
    public void setUp() {
        textTool = new TextTool();
    }

    @After
    public void tearDown() {
        textTool = null;
    }

    /**
     * Metodo che verifica che i metodi setText
     * e getText funzionino correttamente.
     */
    @Test
    public void testSetTextAndGetText() {
        textTool.setText("Ciao");
        assertEquals("Ciao", textTool.getText());
        textTool.setText("Nuovo testo");
        assertEquals("Nuovo testo", textTool.getText());
    }

    /**
     * Metodo verifica che il metodo setEndPoint crei
     * correttamente un oggetto TextAdapter con i valori
     * attesi per posizione, testo e dimensione del font.
     */
    @Test
    public void testSetEndPoint() {
        textTool.setText("Testo di prova");
        // Imposta i punti iniziali (xStart, yStart) tramite riflessione se necessario
        // oppure si assume che siano 0.0 di default
        Shape shape = textTool.setEndPoint(100, 200);
        assertTrue(shape instanceof TextAdapter);
        TextAdapter t = (TextAdapter) shape;
        // xStart e yStart sono 0.0 se non modificati
        assertEquals(0.0, t.getX(), 0.0001);
        assertEquals(0.0, t.getY(), 0.0001);
        assertEquals("Testo di prova", t.getText());
        assertEquals(1.0, t.getFont().getSize(), 0.0001);
    }
}