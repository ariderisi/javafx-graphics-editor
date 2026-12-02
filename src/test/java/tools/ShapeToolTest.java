package tools;

import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;
import newShape.EllipseAdapter;
import newShape.NewShape;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Classe di test per ShapeTool.
 * Verifica il corretto funzionamento dei metodi comuni relativi
 * alle coordinate e alla gestione della forma.
 * <p>
 * Poiché ShapeTool è astratta, usiamo una sottoclasse fittizia anonima.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ShapeToolTest {

    private ShapeTool tool;

    /**
     * Crea un'istanza concreta anonima di ShapeTool,
     * sovrascrivendo setEndPoint con una versione fittizia.
     */
    @Before
    public void setUp() {
        tool = new ShapeTool() {
            @Override
            public Shape setEndPoint(double x, double y) {
                // Imposta le coordinate finali (simulazione)
                this.xEnd = x;
                this.yEnd = y;
                return null; // nessuna forma creata
            }
        };
    }

    /**
     * Verifica che setStartPoint imposti correttamente le coordinate iniziali,
     * e che i metodi getxStart/getyStart le restituiscano correttamente.
     */
    @Test
    public void testSetAndGetStartPoint() {
        tool.setStartPoint(10.0, 20.0);

        // Verifica coordinate iniziali
        assertEquals(10.0, tool.getxStart(), 0.001);
        assertEquals(20.0, tool.getyStart(), 0.001);
    }

    /**
     * Verifica che setxEnd() e setyEnd() impostino correttamente i valori
     * e che i rispettivi getter li restituiscano correttamente.
     */
    @Test
    public void testSetAndGetEndPointDirectly() {
        tool.setxEnd(30.0);
        tool.setyEnd(40.0);

        // Verifica coordinate finali
        assertEquals(30.0, tool.getxEnd(), 0.001);
        assertEquals(40.0, tool.getyEnd(), 0.001);
    }

    /**
     * Verifica il comportamento del metodo astratto setEndPoint()
     * nella sua implementazione di test. Non crea una forma,
     * ma aggiorna i valori interni.
     */
    @Test
    public void testSetEndPointAbstractMethod() {
        Shape result = tool.setEndPoint(50.0, 60.0);

        // Verifica che il risultato sia null (comportamento fittizio)
        assertNull(result);

        // Verifica che le coordinate siano state aggiornate
        assertEquals(50.0, tool.getxEnd(), 0.001);
        assertEquals(60.0, tool.getyEnd(), 0.001);
    }

    /**
     * Verifica che il metodo setShape accetti un NewShape
     * e che getShape restituisca correttamente lo stesso oggetto.
     */
    @Test
    public void testSetAndGetShape() {
        // Crea una forma da test (EllipseAdapter)
        EllipseAdapter ellipse = new EllipseAdapter(100, 150, 30, 20, Color.BLUE, Color.BLACK, 1.0);

        tool.setShape(ellipse); // Imposta la shape

        NewShape shape = tool.getShape(); // Recupera

        // Verifiche
        assertNotNull(shape);                          // Non deve essere null
        assertTrue(shape instanceof EllipseAdapter);   // Deve mantenere il tipo
        assertEquals(ellipse, shape);                  // Deve essere lo stesso oggetto
    }
}
