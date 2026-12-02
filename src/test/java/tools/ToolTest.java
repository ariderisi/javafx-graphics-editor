package tools;

import javafx.scene.shape.Shape;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Classe di test per la classe astratta Tool.
 * Verifica il corretto funzionamento dei metodi getter/setter per le coordinate.
 * Poiché Tool è astratta, viene creata una sottoclasse fittizia inline.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ToolTest {

    private Tool tool;

    /**
     * Inizializza un'istanza anonima di Tool prima di ogni test.
     * Implementa il metodo astratto setEndPoint in modo minimale.
     */
    @Before
    public void setUp() {
        tool = new Tool() {
            @Override
            public Shape setEndPoint(double x, double y) {
                // Simula la modifica delle coordinate finali
                this.xEnd = x;
                this.yEnd = y;
                return null;
            }
        };
    }

    /**
     * Verifica che setStartPoint imposti correttamente xStart e yStart.
     */
    @Test
    public void testSetStartPoint() {
        tool.setStartPoint(10.0, 20.0);

        // Verifica coordinate iniziali
        assertEquals(10.0, tool.getxStart(), 0.001);
        assertEquals(20.0, tool.getyStart(), 0.001);
    }

    /**
     * Verifica setter e getter di xStart.
     */
    @Test
    public void testSetAndGetxStart() {
        tool.setxStart(50.0);

        // Verifica che xStart sia correttamente aggiornato
        assertEquals(50.0, tool.getxStart(), 0.001);
    }

    /**
     * Verifica setter e getter di yStart.
     */
    @Test
    public void testSetAndGetyStart() {
        tool.setyStart(75.0);

        // Verifica che yStart sia correttamente aggiornato
        assertEquals(75.0, tool.getyStart(), 0.001);
    }

    /**
     * Verifica setter e getter di xEnd.
     */
    @Test
    public void testSetAndGetxEnd() {
        tool.setxEnd(120.0);

        // Verifica che xEnd sia correttamente aggiornato
        assertEquals(120.0, tool.getxEnd(), 0.001);
    }

    /**
     * Verifica setter e getter di yEnd.
     */
    @Test
    public void testSetAndGetyEnd() {
        tool.setyEnd(180.0);

        // Verifica che yEnd sia correttamente aggiornato
        assertEquals(180.0, tool.getyEnd(), 0.001);
    }

    /**
     * Verifica che l'implementazione fittizia del metodo astratto
     * setEndPoint modifichi le coordinate finali come previsto.
     */
    @Test
    public void testAbstractSetEndPointImplementation() {
        tool.setEndPoint(200.0, 250.0);

        // Le coordinate finali devono essere aggiornate
        assertEquals(200.0, tool.getxEnd(), 0.001);
        assertEquals(250.0, tool.getyEnd(), 0.001);
    }
}
