package command;

import javafx.scene.Node;
import javafx.scene.shape.Rectangle;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe di test per RotateGroupCommand.
 * Questa classe verifica che il comando di rotazione di un gruppo di nodi funzioni correttamente,
 * sia nell'esecuzione che nel ripristino degli angoli originali.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class RotateGroupCommandTest {

    private List<Node> nodes;
    private List<Double> origAngles;
    private List<Double> finalAngles;
    private RotateGroupCommand command;

    /**
     * Metodo di setup eseguito prima di ogni test:
     * - Crea due Rectangle come esempi concreti di Node.
     * - Imposta per ciascuno l'angolo di rotazione iniziale (scaleX, scaleY non interessano).
     * - Memorizza questi angoli in origAngles.
     * - Definisce gli angoli di destinazione (finalAngles) da applicare.
     * - Inizializza il comando RotateGroupCommand con le liste di nodi e angoli.
     */
    @Before
    public void setUp() {
        // Creiamo due Rectangle come esempi di Node concreti
        Rectangle rect1 = new Rectangle(50, 50);
        Rectangle rect2 = new Rectangle(30, 30);

        // Impostiamo gli angoli di rotazione originali sui rectangle
        rect1.setRotate(0.0);
        rect2.setRotate(45.0);

        // Lista di nodi da ruotare
        nodes = new ArrayList<>();
        nodes.add(rect1);
        nodes.add(rect2);

        // Parallelamente, memorizziamo gli angoli originali
        origAngles = new ArrayList<>();
        origAngles.add(rect1.getRotate());
        origAngles.add(rect2.getRotate());

        // Definiamo gli angoli finali
        finalAngles = new ArrayList<>();
        finalAngles.add(90.0);   // ad esempio, ruotiamo il primo di 90°
        finalAngles.add(180.0);  // e il secondo di 180°

        // Costruiamo il comando
        command = new RotateGroupCommand(nodes, origAngles, finalAngles);
    }

    /**
     * Verifica che execute() di RotateGroupCommand:
     * - Imposti per ogni nodo l'angolo di rotazione pari al valore corrispondente in finalAngles.
     * - Dopo l'esecuzione, ciascun nodo dovrà avere getRotate() == finalAngles.get(i).
     */
    @Test
    public void testExecute_setsNodesToFinalAngles() {
        // Eseguiamo la rotazione
        command.execute();

        // Verifichiamo per ogni nodo che l'angolo di rotazione sia quello finale
        for (int i = 0; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            double expectedAngle = finalAngles.get(i);

            Assert.assertEquals(
                    "Il nodo " + i + " non ha angolo finale corretto dopo execute()",
                    expectedAngle,
                    n.getRotate(),
                    0.0001
            );
        }
    }

    /**
     * Verifica che undo() di RotateGroupCommand:
     * - Dopo una chiamata a execute(), richiami undo() e controlli che ciascun nodo torni
     * all'angolo originale memorizzato in origAngles.
     * - Ciascun nodo dovrà avere getRotate() == origAngles.get(i) dopo il ripristino.
     */
    @Test
    public void testUndo_restoresOriginalAngles() {
        // Eseguiamo prima la rotazione
        command.execute();

        // Ora undo()
        command.undo();

        // Verifichiamo che ogni nodo torni all'angolo originale
        for (int i = 0; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            double expectedAngle = origAngles.get(i);

            Assert.assertEquals(
                    "Il nodo " + i + " non ha angolo originale ripristinato correttamente dopo undo()",
                    expectedAngle,
                    n.getRotate(),
                    0.0001
            );
        }
    }
}
