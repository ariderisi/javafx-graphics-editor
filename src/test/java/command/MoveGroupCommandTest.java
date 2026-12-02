package command;

import javafx.scene.Node;
import javafx.scene.shape.Rectangle;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe di test per il comando MoveGroupCommand.
 * Questa classe verifica che il comando sposti correttamente un gruppo di nodi
 * e che l'operazione di undo ripristini le posizioni originali.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class MoveGroupCommandTest {

    private List<Node> nodes;
    private List<Double> startXList;
    private List<Double> startYList;
    private double dx;
    private double dy;
    private MoveGroupCommand command;

    /**
     * Metodo di setup eseguito prima di ogni test:
     * - Crea due Rectangle come nodi concreti
     * - Imposta le loro posizioni iniziali (layoutX, layoutY)
     * - Raccoglie in liste parallele le coordinate di partenza
     * - Definisce il valore di spostamento dx/dy
     * - Istanzia il comando MoveGroupCommand con questi dati
     */
    @Before
    public void setUp() {
        // Creiamo due Rectangle come esempio di Node concreto
        Rectangle rect1 = new Rectangle(50, 50);
        Rectangle rect2 = new Rectangle(30, 30);

        // Impostiamo le posizioni di partenza sui rectangle
        rect1.setLayoutX(10.0);
        rect1.setLayoutY(20.0);
        rect2.setLayoutX(100.0);
        rect2.setLayoutY(200.0);

        // Lista di nodi da spostare
        nodes = new ArrayList<>();
        nodes.add(rect1);
        nodes.add(rect2);

        // Parallelamente, memorizziamo le coordinate di partenza
        startXList = new ArrayList<>();
        startYList = new ArrayList<>();

        // Salvare i valori di layoutX/layoutY come "start" originali
        startXList.add(rect1.getLayoutX());
        startYList.add(rect1.getLayoutY());
        startXList.add(rect2.getLayoutX());
        startYList.add(rect2.getLayoutY());

        // Definiamo uno spostamento dx, dy
        dx = 15.5;
        dy = -7.25;

        // Costruiamo il comando
        command = new MoveGroupCommand(nodes, startXList, startYList, dx, dy);
    }

    /**
     * Verifica che il metodo execute() di MoveGroupCommand:
     * - Sposti ciascun nodo da (startX, startY) a (startX + dx, startY + dy)
     * - Controlla le coordinate di layoutX e layoutY di tutti i nodi dopo l'esecuzione
     */
    @Test
    public void movesAllNodesByDxDy() {
        // Eseguiamo lo spostamento
        command.execute();

        // Verifichiamo per ogni nodo che layoutX/layoutY siano diventati startX+dx, startY+dy
        for (int i = 0; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            double expectedX = startXList.get(i) + dx;
            double expectedY = startYList.get(i) + dy;

            Assert.assertEquals(
                    "Il nodo " + i + " non è stato spostato correttamente in X",
                    expectedX,
                    n.getLayoutX(),
                    0.0001
            );
            Assert.assertEquals(
                    "Il nodo " + i + " non è stato spostato correttamente in Y",
                    expectedY,
                    n.getLayoutY(),
                    0.0001
            );
        }
    }

    /**
     * Verifica che il metodo undo() di MoveGroupCommand:
     * - Ripristini ciascun nodo alle coordinate originali (startX, startY)
     * - Per testare ciò, prima chiama execute(), poi undo(), quindi controlla i valori di layoutX/layoutY
     */
    @Test
    public void testUndo_restoresOriginalPositions() {
        // Eseguiamo prima lo spostamento
        command.execute();

        // Ora undo()
        command.undo();

        // Verifichiamo che ogni nodo torni alle coordinate di partenza
        for (int i = 0; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            double expectedX = startXList.get(i);
            double expectedY = startYList.get(i);

            Assert.assertEquals(
                    "Il nodo " + i + " non è stato ripristinato correttamente in X",
                    expectedX,
                    n.getLayoutX(),
                    0.0001
            );
            Assert.assertEquals(
                    "Il nodo " + i + " non è stato ripristinato correttamente in Y",
                    expectedY,
                    n.getLayoutY(),
                    0.0001
            );
        }
    }
}
