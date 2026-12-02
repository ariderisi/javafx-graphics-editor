package command;

import javafx.scene.Group;
import javafx.scene.transform.Scale;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe di test per ZoomOutCommand.
 * Questa classe verifica che il comando di zoom in su un gruppo di nodi funzioni correttamente,
 * sia nell'esecuzione che nell'annullamento.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ZoomOutCommandTest {

    private Group group;
    private ZoomOutCommand command;

    /**
     * Metodo di setup che viene eseguito prima di ogni test.
     * Inizializza un nuovo gruppo e un comando ZoomOutCommand.
     */
    @Before
    public void setUp() {
        group = new Group();
        command = new ZoomOutCommand(group);
    }

    /**
     * Test di setup per verificare che il gruppo sia inizializzato e pronto per i test.
     */
    @Test
    public void testExecute() {
        int initialTransforms = group.getTransforms().size();
        command.execute();
        assertEquals(initialTransforms + 1, group.getTransforms().size());
        assertTrue(group.getTransforms().get(initialTransforms) instanceof Scale);
        Scale scale = (Scale) group.getTransforms().get(initialTransforms);
        assertEquals(0.9, scale.getX(), 0.001);
        assertEquals(0.9, scale.getY(), 0.001);
    }

    /**
     * Test di undo per verificare che il comando possa essere annullato correttamente.
     */
    @Test
    public void testUndo() {
        int initialTransforms = group.getTransforms().size();
        command.undo();
        assertEquals(initialTransforms + 1, group.getTransforms().size());
        assertTrue(group.getTransforms().get(initialTransforms) instanceof Scale);
        Scale scale = (Scale) group.getTransforms().get(initialTransforms);
        assertEquals(1.1, scale.getX(), 0.001);
        assertEquals(1.1, scale.getY(), 0.001);
    }
}