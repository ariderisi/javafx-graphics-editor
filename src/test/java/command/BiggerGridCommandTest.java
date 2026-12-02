package command;

import functionality.GridManager;
import javafx.scene.layout.GridPane;
import org.junit.Before;
import org.junit.Test;

public class BiggerGridCommandTest {

    private BiggerGridCommand command;

    // Crea un'istanza di GridManager con una griglia, e inizializza il comando
    @Before
    public void setUp() {
        GridPane[] griglie = new GridPane[]{new GridPane()};
        GridManager gridManager = new GridManager(griglie);
        command = new BiggerGridCommand(gridManager);
    }

    // Verifica che l'esecuzione singola del comando non generi eccezioni
    @Test
    public void testSingleExecute() {
        command.execute();

    }

    // Esegue il comando e poi lo annulla
    // Serve a confermare che la sequenza base execute → undo sia sicura
    @Test
    public void testSingleUndo() {
        command.execute();
        command.undo();
    }

    // Verifica che l'annullamento possa avvenire anche senza una chiamata preventiva a execute
    @Test
    public void testUndoWithoutExecute() {
        command.undo();
    }

    // Applica una sequenza non simmetrica di comandi: ingrandisci → riduci → ingrandisci
    @Test
    public void testExecuteUndoExecute() {
        command.execute();
        command.undo();
        command.execute();
    }

    // Verifica che due esecuzioni consecutive seguite da due annullamenti non causino problemi
    @Test
    public void testDoubleExecuteDoubleUndo() {
        command.execute();
        command.execute();
        command.undo();
        command.undo();
    }
}
