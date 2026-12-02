package tools;

import javafx.scene.paint.Color;
import newShape.EllipseAdapter;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Classe di test per la classe StretchTool.
 * Verifica che il metodo setEndPoint modifichi correttamente
 * i raggi (radiusX, radiusY) di un'ellisse.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class StretchToolTest {

    private StretchTool tool;
    private EllipseAdapter ellipse;

    /**
     * Inizializza una StretchTool e una EllipseAdapter prima di ogni test.
     * L'ellisse è centrata in (100, 100) con raggi iniziali pari a 0.
     */
    @Before
    public void setUp() {
        tool = new StretchTool();
        ellipse = new EllipseAdapter(100, 100, 0, 0, Color.BLUE, Color.BLACK, 1.0);

        // Associa la shape alla StretchTool
        tool.setShape(ellipse);
    }

    /**
     * Verifica che trascinando il mouse verso destra e in basso (150, 130),
     * i raggi vengano aggiornati correttamente come distanza assoluta
     * dal centro (100, 100).
     */
    @Test
    public void testSetEndPoint_DragRightDown() {
        tool.setEndPoint(150, 130);  // Drag → in basso a destra

        // Raggio X = |150 - 100| = 50
        assertEquals(50.0, ellipse.getRadiusX(), 0.001);

        // Raggio Y = |130 - 100| = 30
        assertEquals(30.0, ellipse.getRadiusY(), 0.001);
    }

    /**
     * Verifica che trascinando il mouse verso sinistra e in alto (70, 60),
     * i raggi vengano aggiornati correttamente usando il valore assoluto.
     */
    @Test
    public void testSetEndPoint_DragLeftUp() {
        tool.setEndPoint(70, 60);  // Drag ←↑

        // Raggio X = |70 - 100| = 30
        assertEquals(30.0, ellipse.getRadiusX(), 0.001);

        // Raggio Y = |60 - 100| = 40
        assertEquals(40.0, ellipse.getRadiusY(), 0.001);
    }
}
