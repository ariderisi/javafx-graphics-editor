package command;

import javafx.scene.Group;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Test per il comando GoFrontCommand che sposta una forma in primo piano all'interno di un gruppo.
 * Utilizza JUnit per verificare il corretto funzionamento del comando e del metodo undo.
 *
 * @author Arianna De Risi, Annachiara Coccia
 * Vittorio Caperpentieri, Michele Apuzzo
 */
public class GoFrontCommandTest {

    private Group group;
    private Shape shape1;
    private Shape shape2;
    private Shape shape3;
    private GoFrontCommand command;

    /**
     * Inizializza il gruppo con 3 rettangoli.
     * shape2 è la forma che verrà portata in primo piano tramite il comando.
     */
    @Before
    public void setUp() {
        group = new Group();
        shape1 = new Rectangle(10, 10, 100, 100);
        shape2 = new Rectangle(20, 20, 100, 100);
        shape3 = new Rectangle(30, 30, 100, 100);

        group.getChildren().addAll(shape1, shape2, shape3);
        command = new GoFrontCommand(group, shape2);
    }

    /**
     * Verifica che dopo l'esecuzione del comando, shape2 sia in primo piano.
     * In un Group di JavaFX, l'ultimo elemento nella lista è il più "in alto" visivamente.
     */
    @Test
    public void testExecuteMovesShapeToFront() {
        command.execute();
        // shape2 deve essere l'ultimo elemento (in primo piano)
        assertEquals(shape2, group.getChildren().get(group.getChildren().size() - 1));
    }

    /**
     * Verifica che il metodo undo ripristini l'ordine originale delle forme,
     * riportando shape2 nella sua posizione iniziale (indice 1).
     */
    @Test
    public void testUndoRestoresOriginalPosition() {
        command.execute();
        command.undo();

        assertEquals(shape1, group.getChildren().get(0));
        assertEquals(shape2, group.getChildren().get(1));
        assertEquals(shape3, group.getChildren().get(2));
    }

    /**
     * Verifica che il comando sia riutilizzabile più volte e che undo funzioni correttamente anche in sequenza.
     * Viene eseguita una sequenza: execute → undo → execute.
     */
    @Test
    public void testExecuteAndUndoMultipleTimes() {
        command.execute();
        assertEquals(shape2, group.getChildren().get(group.getChildren().size() - 1));

        command.undo();
        assertEquals(shape1, group.getChildren().get(0));
        assertEquals(shape2, group.getChildren().get(1));
        assertEquals(shape3, group.getChildren().get(2));

        command.execute();
        assertEquals(shape2, group.getChildren().get(group.getChildren().size() - 1));
    }
}
