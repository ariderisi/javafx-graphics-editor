package command;

import newShape.NewShape;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Test per il comando MirrorVerticalCommand che verifica il corretto funzionamento
 * del metodo execute e undo, assicurandosi che il metodo mirrorVertical() della
 * forma venga invocato correttamente.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class MirrorVerticalCommandTest {

    /**
     * Classe fittizia che implementa l'interfaccia NewShape per simulare una forma
     * e testare il comportamento del comando di mirroring verticale.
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
            mirrorCount++;
        }

        @Override
        public void mirrorHorizontal() {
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
    private MirrorVerticalCommand command;

    /**
     * Inizializza l'ambiente di test creando un oggetto MockShape e un'istanza
     * del comando MirrorVerticalCommand associata ad esso.
     */
    @Before
    public void setUp() {
        shape = new MockShape();
        command = new MirrorVerticalCommand(shape);
    }

    /**
     * Verifica che l'esecuzione del comando invochi correttamente il metodo
     * mirrorVertical(), incrementando il contatore a 1.
     */
    @Test
    public void testExecute() {
        command.execute();
        assertEquals(1, shape.mirrorCount);
    }

    /**
     * Verifica che l'operazione di undo invochi nuovamente il metodo mirrorVertical(),
     * portando il contatore a 2.
     */
    @Test
    public void testUndo() {
        command.execute();
        command.undo();
        assertEquals(2, shape.mirrorCount);
    }
}