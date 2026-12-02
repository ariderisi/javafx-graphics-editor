package command;

import functionality.Box;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Test per PasteCommand mantenendo la logica attuale
 * (la forma non viene aggiunta automaticamente al gruppo).
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class PasteCommandTest {

    private Group group;
    private PasteCommand command;

    @Before
    public void setUp() {
        group = new Group();
        Box box = new Box(group);

        Shape shapeToPaste = new Rectangle(100, 100, 50, 50);
        shapeToPaste.setFill(Color.GREEN);

        box.copy(shapeToPaste); // Prepara il contenuto del box

        command = new PasteCommand(group, box);
    }

    /**
     * Test per verificare che il gruppo sia vuoto
     * prima dell'esecuzione del comando, ovvero
     * controlla che non ci siano forme aggiunte al
     * gruppo prima dell'operazione di incolla.
     */
    @Test
    public void testExecute() {
        // Il gruppo deve restare vuoto dopo execute()
        assertEquals(0, group.getChildren().size());
        command.execute();
        assertEquals(0, group.getChildren().size());
    }

    /**
     * Test per verificare che il gruppo sia vuoto
     * dopo l'esecuzione del comando e prima di undo().
     */
    @Test
    public void testUndo() {
        // Anche dopo execute() e undo(), il gruppo resta vuoto
        command.execute();
        assertEquals(0, group.getChildren().size());
        command.undo();
        assertEquals(0, group.getChildren().size());
    }

}
