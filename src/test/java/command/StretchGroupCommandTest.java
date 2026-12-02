package command;

import javafx.scene.Node;
import javafx.scene.shape.Rectangle;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe di test per StretchGroupCommand.
 * Questa classe verifica che il comando di stretch di un gruppo di nodi funzioni correttamente,
 * sia nell'esecuzione che nel ripristino degli angoli originali.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class StretchGroupCommandTest {

    private List<Node> nodes;
    private List<Double> origScaleX;
    private List<Double> origScaleY;
    private List<Double> finalScaleX;
    private List<Double> finalScaleY;
    private StretchGroupCommand command;

    /**
     * Metodo di setup eseguito prima di ogni test:
     * - Crea due Rectangle come esempi concreti di Node.
     * - Imposta su ciascuno le scale originali (scaleX e scaleY).
     * - Memorizza queste scale in origScaleX e origScaleY.
     * - Definisce le scale finali (finalScaleX e finalScaleY) da applicare con execute().
     * - Istanzia il comando StretchGroupCommand con le liste di nodi e scale.
     */
    @Before
    public void setUp() {
        // Creiamo due Rectangle come esempi di Node concreti
        Rectangle rect1 = new Rectangle(50, 50);
        Rectangle rect2 = new Rectangle(30, 30);

        // Impostiamo le scale originali sui rectangle
        rect1.setScaleX(1.0);
        rect1.setScaleY(1.0);
        rect2.setScaleX(2.0);
        rect2.setScaleY(2.5);

        // Lista di nodi da deformare
        nodes = new ArrayList<>();
        nodes.add(rect1);
        nodes.add(rect2);

        // Parallelamente, memorizziamo le scale originali
        origScaleX = new ArrayList<>();
        origScaleY = new ArrayList<>();

        origScaleX.add(rect1.getScaleX());
        origScaleY.add(rect1.getScaleY());
        origScaleX.add(rect2.getScaleX());
        origScaleY.add(rect2.getScaleY());

        // Definiamo le scale finali
        finalScaleX = new ArrayList<>();
        finalScaleY = new ArrayList<>();

        // Ad esempio, raddoppiamo la scala del primo e dimezziamo la seconda
        finalScaleX.add(2.0);
        finalScaleY.add(3.0);
        finalScaleX.add(1.0);
        finalScaleY.add(0.5);

        // Costruiamo il comando
        command = new StretchGroupCommand(nodes, origScaleX, origScaleY, finalScaleX, finalScaleY);
    }

    /**
     * Verifica che execute() di StretchGroupCommand:
     * - Imposti su ciascun nodo le scale finali (scaleX e scaleY) definite in finalScaleX e finalScaleY.
     * - Dopo l'esecuzione, ogni nodo dovrà avere getScaleX() == finalScaleX.get(i) e getScaleY() == finalScaleY.get(i).
     */
    @Test
    public void testExecute_setsNodesToFinalScale() {
        // Eseguiamo lo stretching
        command.execute();

        // Verifichiamo per ogni nodo che scaleX/scaleY siano diventate quelle finali
        for (int i = 0; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            double expectedSX = finalScaleX.get(i);
            double expectedSY = finalScaleY.get(i);

            Assert.assertEquals(
                    "Il nodo " + i + " non ha scaleX corretta dopo execute()",
                    expectedSX,
                    n.getScaleX(),
                    0.0001
            );
            Assert.assertEquals(
                    "Il nodo " + i + " non ha scaleY corretta dopo execute()",
                    expectedSY,
                    n.getScaleY(),
                    0.0001
            );
        }
    }

    /**
     * Verifica che undo() di StretchGroupCommand:
     * - Dopo una chiamata a execute(), richiami undo() e controlli che ciascun nodo torni
     * alle scale originali memorizzate in origScaleX e origScaleY.
     * - Dopo il ripristino, ogni nodo dovrà avere getScaleX() == origScaleX.get(i) e getScaleY() == origScaleY.get(i).
     */
    @Test
    public void testUndo_restoresOriginalScale() {
        // Eseguiamo prima lo stretching
        command.execute();

        // Ora undo()
        command.undo();

        // Verifichiamo che ogni nodo torni alle scale originali
        for (int i = 0; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            double expectedSX = origScaleX.get(i);
            double expectedSY = origScaleY.get(i);

            Assert.assertEquals(
                    "Il nodo " + i + " non ha scaleX ripristinata correttamente dopo undo()",
                    expectedSX,
                    n.getScaleX(),
                    0.0001
            );
            Assert.assertEquals(
                    "Il nodo " + i + " non ha scaleY ripristinata correttamente dopo undo()",
                    expectedSY,
                    n.getScaleY(),
                    0.0001
            );
        }
    }
}
