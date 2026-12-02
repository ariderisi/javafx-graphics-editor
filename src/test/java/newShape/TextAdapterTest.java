package newShape;

import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Classe di test per TextAdapter.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class TextAdapterTest {

    private TextAdapter textAdapter;

    /**
     * Inizializza un oggetto TextAdapter prima di ogni test.
     */
    @Before
    public void setUp() {
        textAdapter = new TextAdapter(10, 20, "Testo", Color.RED, Color.BLACK, Font.font(12));
    }

    @After
    public void tearDown() {
        textAdapter = null;
    }

    /**
     * Metodo che verifica la corretta creazione dell'oggetto TextAdapter.
     */
    @Test
    public void testToString() {
        String s = textAdapter.toString();
        assertTrue(s.startsWith("Text;"));
        assertTrue(s.contains("Testo"));
    }

    /**
     * Verifica che il metodo stringTotext ricrei correttamente un oggetto TextAdapter
     */
    @Test
    public void stringToText() {
        String s = textAdapter.toString().substring("Text;".length());
        TextAdapter t2 = (TextAdapter) TextAdapter.stringToText(s);
        assertEquals(textAdapter.getX(), t2.getX(), 0.0001);
        assertEquals(textAdapter.getY(), t2.getY(), 0.0001);
        assertEquals(textAdapter.getText(), t2.getText());
        assertEquals(textAdapter.getFill(), t2.getFill());
        assertEquals(textAdapter.getStroke(), t2.getStroke());
        assertEquals(textAdapter.getFont().getSize(), t2.getFont().getSize(), 0.0001);
        assertEquals(textAdapter.getScaleX(), t2.getScaleX(), 0.0001);
        assertEquals(textAdapter.getScaleY(), t2.getScaleY(), 0.0001);
        assertEquals(textAdapter.getRotate(), t2.getRotate(), 0.0001);
    }

    /**
     * Metodo che verifica lo spostamento dell'oggetto TextAdapter.
     */
    @Test
    public void move() {
        textAdapter.move(30, 40);
        assertEquals(30, textAdapter.getX(), 0.0001);
        assertEquals(40, textAdapter.getY(), 0.0001);
    }

    /**
     * Metodo che verifica lo stretch dell'oggetto TextAdapter.
     */
    @Test
    public void stretch() {
        double oldFontSize = textAdapter.getFont().getSize();
        textAdapter.stretch(50, 60);
        assertNotEquals(oldFontSize, textAdapter.getFont().getSize(), 0.0001);
    }

    /**
     * Metodo che verifica la resize dell'oggetto TextAdapter.
     */
    @Test
    public void newResize() {
        double oldSize = textAdapter.getFont().getSize();
        textAdapter.newResize(2.0);
        assertEquals(oldSize * 2.0, textAdapter.getFont().getSize(), 0.0001);
    }

    /**
     * Metodo che verifica la rotazione dell'oggetto TextAdapter.
     */
    @Test
    public void rotate() {
        textAdapter.rotate(45);
        assertEquals(45, textAdapter.getRotate(), 0.0001);
    }

    /**
     * Metodo che verifica il mirroring verticale dell'oggetto TextAdapter.
     */
    @Test
    public void mirrorVertical() {
        double oldScaleX = textAdapter.getScaleX();
        textAdapter.setRotationAngle(30);
        textAdapter.mirrorVertical();
        assertEquals(-oldScaleX, textAdapter.getScaleX(), 0.0001);
        assertEquals(-30, textAdapter.getRotationAngle(), 0.0001);
    }

    /**
     * Metodo che verifica il mirroring orizzontale dell'oggetto TextAdapter.
     */
    @Test
    public void mirrorHorizontal() {
        double oldScaleY = textAdapter.getScaleY();
        textAdapter.setRotationAngle(45);
        textAdapter.mirrorHorizontal();
        assertEquals(-oldScaleY, textAdapter.getScaleY(), 0.0001);
        assertEquals(315, textAdapter.getRotationAngle(), 0.0001);
    }

    /**
     * Metodo che verifica lo spostamento dell'oggetto TextAdapter con un offset.
     */
    @Test
    public void moveOffset() {
        double oldX = textAdapter.getX();
        double oldY = textAdapter.getY();
        textAdapter.moveOffset(5);
        assertEquals(oldX + 5, textAdapter.getX(), 0.0001);
        assertEquals(oldY + 5, textAdapter.getY(), 0.0001);
    }
}