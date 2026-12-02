package command;

import javafx.scene.Node;

import java.util.List;

/**
 * Comando per spostare un gruppo di nodi di una certa distanza (dx, dy).
 * <ul>
 * <li>Alla chiamata di {@code execute()}, sposta ogni nodo partendo dalla sua
 * posizione originale.</li>
 * <li>Alla chiamata di {@code undo()}, ripristina ogni nodo alla posizione
 * iniziale.</li>
 * </ul>
 *
 * Questo comando è utile per l'implementazione dell'Undo/Redo su movimenti
 * collettivi.
 *
 * Gli spostamenti avvengono settando esplicitamente le coordinate
 * {@code layoutX} e {@code layoutY} rispetto alla posizione iniziale salvata.
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class MoveGroupCommand implements Command {

    private final List<Node> nodesToMove;
    private final List<Double> startXList;  // layoutX originali
    private final List<Double> startYList;  // layoutY originali
    private final double dx;
    private final double dy;

    /**
     * @param nodesToMove lista di nodi da spostare
     * @param startXList lista delle coordinate layoutX originali
     * @param startYList lista delle coordinate layoutY originali
     * @param dx spostamento orizzontale da applicare
     * @param dy spostamento verticale da applicare
     */
    public MoveGroupCommand(
            List<Node> nodesToMove,
            List<Double> startXList,
            List<Double> startYList,
            double dx,
            double dy
    ) {
        this.nodesToMove = nodesToMove;
        this.startXList = startXList;
        this.startYList = startYList;
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Esegue lo spostamento dei nodi. Ogni nodo viene posizionato a (startX +
     * dx, startY + dy).
     */
    @Override
    public void execute() {
        for (int i = 0; i < nodesToMove.size(); i++) {
            Node n = nodesToMove.get(i);
            double origX = startXList.get(i);
            double origY = startYList.get(i);
            // Imposto esattamente origX + dx, origY + dy
            n.setLayoutX(origX + dx);
            n.setLayoutY(origY + dy);
        }
    }

    /**
     * Annulla lo spostamento, riportando ogni nodo alla posizione iniziale
     * (startX, startY).
     */
    @Override
    public void undo() {
        for (int i = 0; i < nodesToMove.size(); i++) {
            Node n = nodesToMove.get(i);
            double origX = startXList.get(i);
            double origY = startYList.get(i);
            // Torno alla posizione di partenza
            n.setLayoutX(origX);
            n.setLayoutY(origY);
        }
    }
}
