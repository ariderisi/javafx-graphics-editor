package newShape;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe di test per RectangleAdapter.
 * Verifica costruttori, serializzazione e deserializzazione.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class RectangleAdapterTest {

    /**
     * Verifica che il costruttore base imposti correttamente
     * posizione e dimensioni del rettangolo.
     */
    @Test
    public void testBasicConstructor() {
        RectangleAdapter rect = new RectangleAdapter(10, 20, 30, 40);

        // Verifica posizione e dimensioni iniziali
        assertEquals(10.0, rect.getX(), 0.001);
        assertEquals(20.0, rect.getY(), 0.001);
        assertEquals(30.0, rect.getWidth(), 0.001);
        assertEquals(40.0, rect.getHeight(), 0.001);
    }

    /**
     * Verifica la correttezza della serializzazione e deserializzazione:
     * toString() e stringToRectangle() devono produrre un oggetto equivalente.
     */
    @Test
    public void testToStringAndStringToRectangle() {
        RectangleAdapter original = new RectangleAdapter(50, 60, 100, 120, Color.YELLOW, Color.BLACK, 3.0);
        original.setRotate(15);  // Imposta angolo di rotazione

        // Serializza l'oggetto in stringa
        String serialized = original.toString();

        // Rimuove il prefisso "Rectangle;" per permettere il parsing corretto
        String cleaned = serialized.substring(serialized.indexOf(";") + 1);

        // Converte la stringa in oggetto RectangleAdapter
        Rectangle parsed = RectangleAdapter.stringToRectangle(cleaned);
        assertTrue(parsed instanceof RectangleAdapter);

        RectangleAdapter rect = (RectangleAdapter) parsed;

        // Verifica che tutti gli attributi siano mantenuti
        assertEquals(original.getX(), rect.getX(), 0.001);
        assertEquals(original.getY(), rect.getY(), 0.001);
        assertEquals(original.getWidth(), rect.getWidth(), 0.001);
        assertEquals(original.getHeight(), rect.getHeight(), 0.001);
        assertEquals(original.getFill(), rect.getFill());
        assertEquals(original.getStroke(), rect.getStroke());
        assertEquals(original.getStrokeWidth(), rect.getStrokeWidth(), 0.001);
        assertEquals(original.getRotate(), rect.getRotate(), 0.001);
    }

    /**
     * Verifica che lo spostamento del rettangolo (metodo move)
     * imposti nuove coordinate lasciando invariata la dimensione.
     */
    @Test
    public void testMove() {
        RectangleAdapter rect = new RectangleAdapter(10, 20, 30, 40);
        rect.move(100, 200); // Sposta in (100, 200)

        assertEquals(100, rect.getX(), 0.001);
        assertEquals(200, rect.getY(), 0.001);
    }

    /**
     * Verifica che stretch() ridimensioni il rettangolo correttamente
     * in base alla nuova posizione passata.
     */
    @Test
    public void testStretch() {
        RectangleAdapter rect = new RectangleAdapter(50, 60, 10, 20);
        rect.stretch(70, 90); // Differenza: x = 20, y = 30

        // I nuovi width e height sono le distanze assolute
        assertEquals(Math.abs(50 - 70), rect.getWidth(), 0.001);
        assertEquals(Math.abs(60 - 90), rect.getHeight(), 0.001);

        // Le coordinate iniziali non cambiano
        assertEquals(50, rect.getX(), 0.001);
        assertEquals(60, rect.getY(), 0.001);
    }

    /**
     * Verifica che newResize() aumenti le dimensioni del rettangolo
     * in base al fattore dato, mantenendo la posizione iniziale.
     */
    @Test
    public void testNewResize() {
        RectangleAdapter rect = new RectangleAdapter(0, 0, 10, 20);
        rect.newResize(2.0); // Doppia scala

        assertEquals(20, rect.getWidth(), 0.001);
        assertEquals(40, rect.getHeight(), 0.001);
    }

    /**
     * Verifica che mirrorVertical() inverta l'angolo di rotazione
     * rispetto all’asse verticale.
     */
    @Test
    public void testMirrorVertical() {
        RectangleAdapter rect = new RectangleAdapter(0, 0, 10, 20);
        rect.setRotationAngle(30);

        rect.mirrorVertical();

        assertEquals(-30, rect.getRotationAngle(), 0.001); // Angolo invertito
        assertEquals(-30, rect.getRotate(), 0.001);        // getRotate() riflette il valore
    }

    /**
     * Verifica che mirrorHorizontal() rifletta correttamente l’angolo di rotazione
     * sull’asse orizzontale (360 - angolo).
     */
    @Test
    public void testMirrorHorizontal() {
        RectangleAdapter rect = new RectangleAdapter(0, 0, 10, 20);
        rect.setRotationAngle(45);

        rect.mirrorHorizontal();

        assertEquals(135, rect.getRotationAngle(), 0.001); // 180 - 45
        assertEquals(135, rect.getRotate(), 0.001);
    }

    /**
     * Verifica che moveOffset() aggiunga l’offset specificato
     * sia a X che a Y del rettangolo.
     */
    @Test
    public void testMoveOffset() {
        RectangleAdapter rect = new RectangleAdapter(10, 20, 5, 5);
        rect.moveOffset(15); // Sposta di +15 in X e Y

        assertEquals(25, rect.getX(), 0.001);
        assertEquals(35, rect.getY(), 0.001);
    }
}
