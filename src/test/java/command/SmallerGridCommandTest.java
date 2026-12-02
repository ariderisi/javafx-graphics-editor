package command;

import functionality.GridManager;
import javafx.scene.layout.GridPane;
import org.junit.Before;
import org.junit.Test;

/**
 * Test per il comando SmallerGridCommand.
 * Verifica che il comando funzioni correttamente in vari scenari,
 * inclusi casi di esecuzione singola, annullamento e sequenze multiple.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class SmallerGridCommandTest {

    private SmallerGridCommand command;

    // Inizializza GridManager con una griglia e crea l'istanza del comando da testare
    @Before
    public void setUp() {
        GridPane[] griglie = new GridPane[]{new GridPane()};
        GridManager gridManager = new GridManager(griglie);
        command = new SmallerGridCommand(gridManager);
    }

    // Verifica che una singola esecuzione del comando non sollevi eccezioni
    @Test
    public void testSingleExecute() {
        command.execute();
    }

    // Esegue il comando e poi lo annulla
    // Serve a verificare che la sequenza base execute → undo sia stabile
    @Test
    public void testSingleUndo() {
        command.execute();
        command.undo();
    }

    // Verifica che sia possibile chiamare undo anche senza una chiamata precedente a execute
    @Test
    public void testUndoWithoutExecute() {
        command.undo();
    }

    // Verifica la correttezza della sequenza: riduci → ripristina → riduci
    @Test
    public void testExecuteUndoExecute() {
        command.execute();
        command.undo();
        command.execute();
    }

    // Applica due riduzioni di seguito, poi due annullamenti consecutivi
    // Serve a testare la resistenza del comando a chiamate multiple
    @Test
    public void testDoubleExecuteDoubleUndo() {
        command.execute();
        command.execute();
        command.undo();
        command.undo();
    }
}
