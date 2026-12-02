package tools;

import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;

import static org.junit.Assert.*;

/**
 * Classe di test per verificare il corretto funzionamento del MoveTool.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class MoveToolTest {

    private MoveTool moveTool;

    @Before
    public void setUp() {
        moveTool = new MoveTool();
    }

    /**
     * Classe di test fittizia che estende {@link javafx.scene.shape.Rectangle} e
     * implementa l'interfaccia {@code newShape.NewShape}.
     * <p>
     * Scopo:
     * <ul>
     *   <li>Estendere {@code Rectangle} per consentire l'utilizzo come vera
     *      {@code Shape} JavaFX nei test, sfruttando i metodi e le proprietà grafiche reali.</li>
     *   <li>Implementare {@code newShape.NewShape} per simulare il comportamento delle
     *      forme personalizzate dell'applicazione e testare i metodi che richiedono questa interfaccia,
     *      in particolare {@link newShape.NewShape#move(double, double)}.</li>
     * </ul>
     * Questa classe permette di verificare che {@code MoveTool} invochi correttamente
     * il metodo {@code move} e di tracciare i parametri passati e l'effettiva chiamata del metodo.
     */
    private static class TestRectangle extends Rectangle implements newShape.NewShape {
        private double movedX;
        private double movedY;
        private boolean moveCalled = false;

        @Override
        public void move(double x, double y) {
            this.movedX = x;
            this.movedY = y;
            this.moveCalled = true;
        }

        @Override
        public void stretch(double x, double y) {
        }

        @Override
        public void newResize(double r) {
        }

        @Override
        public void rotate(double angle) {
        }

        @Override
        public double getRotationAngle() {
            return 0;
        }

        @Override
        public void setRotationAngle(double rotationAngle) {
        }

        @Override
        public void mirrorVertical() {
        }

        @Override
        public void mirrorHorizontal() {
        }

        @Override
        public void moveOffset(double r) {
        }

        @Override
        public String toCustomString() {
            return "";
        }

        public double getMovedX() {
            return movedX;
        }

        public double getMovedY() {
            return movedY;
        }

        public boolean isMoveCalled() {
            return moveCalled;
        }
    }

    /**
     * Test che verifica il comportamento di {@link MoveTool#setEndPoint(double, double)}
     * quando il campo protetto 'shape' non è inizializzato (null).
     * <p>
     * Il metodo dovrebbe restituire {@code null} senza lanciare eccezioni,
     * anche se la documentazione suggerisce la possibilità di una {@link IllegalStateException}.
     * </p>
     */
    @Test
    public void testSetEndPointWithoutShape() {
        Shape result = moveTool.setEndPoint(15.0, 30.0);
        assertNull("Quando shape è null, il metodo dovrebbe restituire null", result);
    }

    /**
     * Test che verifica il comportamento di {@link MoveTool#setEndPoint(double, double)}
     * quando il campo protetto 'shape' è impostato con una istanza di {@link TestRectangle}.
     * <p>
     * Il test controlla che:
     * <ul>
     *   <li>Il metodo {@code move(x, y)} venga effettivamente chiamato sulla shape.</li>
     *   <li>I parametri passati a {@code move} corrispondano a quelli forniti al metodo.</li>
     *   <li>Il valore restituito da {@code setEndPoint} sia la stessa istanza di {@code TestRectangle} utilizzata.</li>
     * </ul>
     * Viene utilizzata la reflection per impostare il campo protetto 'shape' della superclasse {@code ShapeTool}.
     *
     * @throws Exception in caso di errori di reflection
     */
    @Test
    public void testSetEndPointWithShape() throws Exception {
        // 1. Creiamo una TestRectangle e la iniettiamo via reflection
        TestRectangle rectTest = new TestRectangle();

        // Recupero il campo 'shape' dalla superclasse ShapeTool (campo protetto)
        Field shapeField = MoveTool.class.getSuperclass().getDeclaredField("shape");
        shapeField.setAccessible(true);
        shapeField.set(moveTool, rectTest);

        // 2. Invoco setEndPoint e catturo il risultato
        double targetX = 42.5;
        double targetY = -17.3;
        Shape returned = moveTool.setEndPoint(targetX, targetY);

        // 3. Verifico che move(x,y) sia stato invocato correttamente sulla TestRectangle
        assertTrue("Il metodo move(x,y) dovrebbe essere stato" +
                "chiamato su TestRectangle", rectTest.isMoveCalled());
        assertEquals("La coordinata X passata a move() non" +
                "corrisponde", targetX, rectTest.getMovedX(), 0.0);
        assertEquals("La coordinata Y passata a move() non" +
                "corrisponde", targetY, rectTest.getMovedY(), 0.0);

        // 4. Verifico che l'oggetto restituito sia esattamente la stessa TestRectangle
        assertSame("Il risultato di setEndPoint dovrebbe" +
                "essere l'istanza di TestRectangle", rectTest, returned);
    }

}