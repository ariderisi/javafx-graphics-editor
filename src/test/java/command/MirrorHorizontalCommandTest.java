package command;

import newShape.NewShape;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Test per il comando MirrorHorizontalCommand che verifica il corretto funzionamento
 * del mirroring orizzontale su una forma.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class MirrorHorizontalCommandTest {

    /**
     * Classe fittizia che implementa l'interfaccia NewShape per simulare una forma
     * e verificare che il comando di mirroring orizzontale venga applicato correttamente.
     */
    private static class MockShape implements NewShape {
        int mirrorCount = 0;

        @Override
        public void move(double x, double y) {
        }

        @Override
        public void stretch(double x, double y) {
        }

        @Override
        public void newResize(double r) {
        }

        @Override
        public void rotate(double r) {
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
            mirrorCount++;
        }

        @Override
        public void moveOffset(double r) {
        }

        @Override
        public String toCustomString() {
            return "MockShape";
        }
    }

    private MockShape shape;
    private MirrorHorizontalCommand command;


    /**
     * Inizializza il test creando un oggetto MockShape e associandolo a un
     * comando MirrorHorizontalCommand.
     */
    @Before
    public void setUp() {
        shape = new MockShape();
        command = new MirrorHorizontalCommand(shape);
    }

    /**
     * Verifica che l'esecuzione del comando invochi il metodo mirrorHorizontal()
     * esattamente una volta.
     */
    @Test
    public void testExecute() {
        command.execute();
        assertEquals(1, shape.mirrorCount);
    }

    /**
     * Verifica che l'operazione di undo applichi nuovamente il mirroring orizzontale,
     * portando il conteggio delle chiamate a due.
     */
    @Test
    public void testUndo() {
        command.execute();
        command.undo();
        assertEquals(2, shape.mirrorCount);
    }
}