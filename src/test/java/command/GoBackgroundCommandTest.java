package command;

import static org.junit.Assert.*;
import javafx.scene.Group;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import org.junit.Before;
import org.junit.Test;

/**
 * Test per il comando GoBackgroundCommand.
 * Questo comando sposta una forma specificata sullo sfondo di un gruppo.
 * Si assume che il gruppo contenga almeno tre forme.
 *
 * @author Arianna De Risi, Annachiara Coccia
 * Vittorio Caperpentieri, Michele Apuzzo
 */
public class GoBackgroundCommandTest {

    private Group group;
    private Shape shape1;
    private Shape shape2;
    private Shape shape3;
    private GoBackgroundCommand command;
    /**
     * Inizializza un Group con tre rettangoli.
     * shape2 è la forma su cui verrà eseguito il comando GoBackgroundCommand.
     * L'ordine iniziale sarà: [shape1, shape2, shape3]
     */
    @Before
    public void setUp() {
        group = new Group();
        shape1 = new Rectangle(10, 10, 100, 100);
        shape2 = new Rectangle(20, 20, 100, 100);
        shape3 = new Rectangle(30, 30, 100, 100);

        group.getChildren().addAll(shape1, shape2, shape3);
        command = new GoBackgroundCommand(group, shape2);
    }
    /**
     * Verifica che l'esecuzione del comando sposti shape2 sullo sfondo.
     * In JavaFX, il primo elemento della lista è quello "più dietro".
     */
    @Test
    public void testExecuteMovesShapeToBack() {
        command.execute();
        assertEquals(shape2, group.getChildren().get(0));
    }
    /**
     * Verifica che il metodo undo ripristini shape2 alla sua posizione originale.
     * L'ordine iniziale era: shape1, shape2, shape3
     * Dopo execute() shape2 è in posizione 0.
     * Dopo undo(), deve tornare in posizione 1.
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
     * Verifica che il comando possa essere eseguito e annullato più volte senza problemi.
     * Si esegue: execute() → undo() → execute()
     */
    @Test
    public void testExecuteAndUndoMultipleTimes() {
        command.execute();
        assertEquals(shape2, group.getChildren().get(0));

        command.undo();
        assertEquals(shape1, group.getChildren().get(0));
        assertEquals(shape2, group.getChildren().get(1));
        assertEquals(shape3, group.getChildren().get(2));

        command.execute();
        assertEquals(shape2, group.getChildren().get(0));
    }
}
