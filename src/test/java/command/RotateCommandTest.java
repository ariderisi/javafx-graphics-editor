package command;

import newShape.NewShape;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

import static org.junit.Assert.assertEquals;

/**
 * Test per RotateCommand che verifica l'esecuzione
 * e l'annullamento della rotazione di una forma.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class RotateCommandTest {
    private NewShape shape;
    private RotateCommand command;


    /**
     * Metodo di setup eseguito prima di ogni test:
     * - Crea un proxy dinamico che implementa l’interfaccia NewShape
     * intercettando chiamate a getRotationAngle e setRotationAngle
     * per simulare un oggetto NewShape reale senza dipendere da implementazioni concrete.
     * - Inizializza l’angolo di rotazione originale della shape a 10.0.
     * - Istanzia il comando RotateCommand con la shape proxy e l’angolo finale (45.0).
     */
    @Before
    public void setUp() {
        // Create a dynamic proxy to stub NewShape methods
        shape = (NewShape) Proxy.newProxyInstance(
                NewShape.class.getClassLoader(),
                new Class[]{NewShape.class},
                new InvocationHandler() {
                    private double rotationAngle;

                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        String name = method.getName();
                        if ("getRotationAngle".equals(name)) {
                            return rotationAngle;
                        } else if ("setRotationAngle".equals(name)) {
                            rotationAngle = (Double) args[0];
                            return null;
                        }
                        // For other methods, return default values or no-op
                        Class<?> returnType = method.getReturnType();
                        if (returnType.isPrimitive()) {
                            if (returnType.equals(double.class)) return 0.0;
                            if (returnType.equals(boolean.class)) return false;
                            if (returnType.equals(int.class)) return 0;
                        }
                        return null;
                    }
                }
        );

        // Initialize angle and command
        shape.setRotationAngle(10.0);
        command = new RotateCommand(shape, 45.0);
    }

    /**
     * Verifica che execute() imposti correttamente l’angolo di rotazione finale:
     * - Chiama command.execute(), quindi controlla che getRotationAngle torni 45.0.
     */
    @Test
    public void testExecute() {
        command.execute();
        assertEquals("The shape should be rotated to the new angle", 45.0,
                shape.getRotationAngle(), 0.0001);
    }

    /**
     * Verifica che undo() ripristini l’angolo originale dopo l’esecuzione:
     * - Chiama prima command.execute() per applicare la rotazione a 45.0,
     * poi chiama command.undo() e controlla che getRotationAngle torni a 10.0.
     */
    @Test
    public void testUndo() {
        command.execute();
        command.undo();
        assertEquals("Undo should restore the original angle", 10.0,
                shape.getRotationAngle(), 0.0001);
    }
}