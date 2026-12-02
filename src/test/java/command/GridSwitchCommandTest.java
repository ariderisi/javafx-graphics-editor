package command;

import functionality.GridManager;
import javafx.scene.layout.GridPane;
import org.junit.Before;
import org.junit.Test;

/**
 * Test per il comando GridSwitchCommand.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class GridSwitchCommandTest {

    private GridSwitchCommand command;

    // Inizializza GridManager con una griglia fittizia per permettere l'esecuzione dei comandi
    @Before
    public void setUp() {
        GridPane[] griglie = new GridPane[]{new GridPane()};
        GridManager gridManager = new GridManager(griglie);
        command = new GridSwitchCommand(gridManager);
    }

    // Esegue un solo toggle della griglia. Non viene verificato lo stato, solo che non ci siano errori.
    @Test
    public void testSingleExecute() {
        command.execute();
    }

    // Esegue toggle e poi lo annulla. Il test è superato se non vengono sollevate eccezioni.
    @Test
    public void testSingleUndo() {
        command.execute();
        command.undo();
    }

    // Esegue una sequenza alternata: toggle → toggle → toggle
    // Serve a verificare che l'alternanza delle chiamate non causi problemi.
    @Test
    public void testExecuteUndoExecute() {
        command.execute(); // toggle 1
        command.undo();    // toggle 2
        command.execute(); // toggle 3
    }

    // Chiama undo senza eseguire prima il comando.
    // Il test verifica che la chiamata sia comunque sicura e non sollevi errori.
    @Test
    public void testUndoWithoutExecute() {
        command.undo();
    }

    // Applica due toggle consecutivi, poi annulla due volte.
    // Verifica che l'esecuzione ripetuta e l'annullamento siano entrambi tollerati.
    @Test
    public void testExecuteTwiceThenUndoTwice() {
        command.execute();
        command.execute();
        command.undo();
        command.undo();
    }
}
