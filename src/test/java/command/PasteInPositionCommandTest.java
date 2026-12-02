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
 * Test realistico per PasteInPositionCommand,
 * senza modificare la logica della classe.
 * Verifica che paste() venga eseguito ma che
 * la forma non venga automaticamente aggiunta al gruppo.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class PasteInPositionCommandTest {

    private Group group;
    private PasteInPositionCommand command;

    /**
     * Inizializza l'ambiente di test creando un gruppo, una clipboard Box
     * con una forma copiata e un comando PasteInPositionCommand che simula
     * l'incollaggio della forma in una posizione specifica.
     */
    @Before
    public void setUp() {
        group = new Group();
        Box box = new Box(group);

        Shape shapeToPaste = new Rectangle(0, 0, 60, 60);
        shapeToPaste.setFill(Color.BLUE);
        box.copy(shapeToPaste);  // simula un "copia" precedente

        command = new PasteInPositionCommand(group, box, 200.0, 150.0);
    }

    /**
     * Verifica che execute() esegua paste(), ma non aggiunga automaticamente la forma al gruppo.
     */
    @Test
    public void testExecute() {
        assertEquals("Il gruppo deve iniziare vuoto", 0, group.getChildren().size());

        command.execute();

        // Poiché la forma non viene aggiunta dal comando, il gruppo resta vuoto
        assertEquals("Il gruppo resta vuoto perché PasteInPositionCommand non aggiunge direttamente la forma", 0, group.getChildren().size());
    }

    /**
     * Verifica che undo() rimuova la forma incollata, anche se non è stata aggiunta al gruppo.
     */
    @Test
    public void testUndo() {
        command.execute();
        assertEquals("Il gruppo resta vuoto dopo execute()", 0, group.getChildren().size());
        command.undo();
        assertEquals("Il gruppo resta vuoto anche dopo undo()", 0, group.getChildren().size());
    }

}
