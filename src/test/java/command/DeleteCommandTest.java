package command;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Classe di test per DeleteCommand.
 * Verifica il corretto comportamento di execute() e undo().
 *
 * @author Arianna De Risi, Annachiara Coccia
 * Vittorio Caperpentieri, Michele Apuzzo
 */
public class DeleteCommandTest {

    private Group group;
    private Shape shape;
    private DeleteCommand command;

    @Before
    public void setUp() {
        // Inizializza un nuovo Group e una forma base
        group = new Group();
        shape = new Rectangle(50, 50, 100, 60);
        shape.setFill(Color.BLUE);

        // Aggiunge inizialmente la shape al gruppo (come se fosse disegnata)
        group.getChildren().add(shape);

        // Istanzia il comando Delete
        command = new DeleteCommand(group, shape);
    }

    /**
     * Verifica che execute() rimuova correttamente la forma dal gruppo.
     */
    @Test
    public void testExecute() {
        assertTrue("La forma deve essere presente prima di execute()", group.getChildren().contains(shape));
        command.execute();
        assertFalse("La forma deve essere rimossa dopo execute()", group.getChildren().contains(shape));
    }

    /**
     * Questo test verifica che chiamare due volte execute() non causi errori o eccezioni.
     * Serve a garantire che il comando sia robusto anche se viene invocato più volte consecutivamente.
     */
    @Test
    public void testDoubleExecute() {
        command.execute();
        command.execute();  // la seconda chiamata deve essere sicura

        assertFalse("La forma deve essere rimossa anche dopo doppio execute", group.getChildren().contains(shape));
    }

    /**
     * Verifica che l'operazione di undo reinserisca correttamente la forma
     * nel gruppo dopo che è stata rimossa tramite execute().
     */
    @Test
    public void testUndo() {
        command.execute(); // Rimuove la forma dal gruppo
        assertFalse("La forma deve essere rimossa dopo execute()", group.getChildren().contains(shape));

        command.undo(); // Ripristina la forma nel gruppo
        assertTrue("La forma deve essere reinserita dopo undo()", group.getChildren().contains(shape));
    }
}
