package newShape;

import javafx.scene.paint.Color;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

/**
 * Classe di test per il PolygonAdapter.
 * Contiene test per i metodi move, stretch, newResize, rotate, mirrorVertical, mirrorHorizontal e moveOffset.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class PolygonAdapterTest {

    private PolygonAdapter polygon;

    /**
     * Metodo di setup che inizializza un poligono con punti specifici.
     */
    @Before
    public void setUp() {
        ArrayList<Double> points = new ArrayList<>();
        points.add(0.0);
        points.add(0.0);
        points.add(2.0);
        points.add(0.0);
        points.add(1.0);
        points.add(2.0);
        polygon = new PolygonAdapter(points, Color.RED, Color.BLACK);
    }

    @After
    public void tearDown() {
        polygon = null;
    }

    /**
     * Testa lo spostamento del poligono.
     */
    @Test
    public void move() {
        double oldX = polygon.getPoints().get(0);
        double oldY = polygon.getPoints().get(1);
        polygon.move(10, 20);
        assertNotEquals(oldX, polygon.getPoints().get(0));
        assertNotEquals(oldY, polygon.getPoints().get(1));
    }

    /**
     * Testo lo stretch del poligono.
     */
    @Test
    public void stretch() {
        ArrayList<Double> before = new ArrayList<>(polygon.getPoints());
        polygon.stretch(5, 5);
        assertNotEquals(before, polygon.getPoints());
    }

    /**
     * Testa il metodo newResize del poligono.
     * Verifica che i punti vengano modificati correttamente.
     */
    @Test
    public void newResize() {
        ArrayList<Double> before = new ArrayList<>(polygon.getPoints());
        polygon.newResize(2.0);
        assertNotEquals(before, polygon.getPoints());
    }

    /**
     * Testa la rotazione del poligono.
     */
    @Test
    public void rotate() {
        polygon.rotate(45);
        assertEquals(45, polygon.getRotate(), 0.0001);
    }


    /**
     * Testa il mirroring vertical del poligono.
     */
    @Test
    public void mirrorVertical() {
        polygon.setRotate(45);
        polygon.mirrorVertical();
        assertEquals(-45, polygon.getRotate(), 0.0001);
    }

    /**
     * Testa il mirroring orizzontale del poligono.
     */
    @Test
    public void mirrorHorizontal() {
        polygon.setRotate(45);
        polygon.mirrorHorizontal();
        assertEquals(135, polygon.getRotate(), 0.0001);
    }

    /**
     * Testa il metodo moveOffset del poligono.
     */
    @Test
    public void moveOffset() {
        double oldX = polygon.getPoints().get(0);
        double oldY = polygon.getPoints().get(1);
        polygon.moveOffset(10);
        assertNotEquals(oldX, polygon.getPoints().get(0));
        assertNotEquals(oldY, polygon.getPoints().get(1));
    }

}