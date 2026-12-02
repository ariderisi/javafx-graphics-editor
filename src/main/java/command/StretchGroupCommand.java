package command;

import javafx.scene.Node;

import java.util.List;

/**
 * Comando per deformare (stretch) un gruppo di nodi di JavaFX 
 * applicando una modifica delle scale {@code scaleX} e {@code scaleY}.
 * <ul>
 *     <li>Il metodo {@code execute()} applica le scale finali a ciascun nodo.</li>
 *     <li>Il metodo {@code undo()} ripristina le scale originali.</li>
 * </ul>
 * 
 * Questo comando è utile per implementare funzionalità di trasformazione grafica 
 * e supportare operazioni di undo/redo su deformazioni orizzontali e verticali.
 * 
 * Ogni nodo può essere scalato indipendentemente lungo X e Y.
 * 
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class StretchGroupCommand implements Command {
    private final List<Node> nodesToStretch;
    private final List<Double> origScaleX;
    private final List<Double> origScaleY;
    private final List<Double> finalScaleX;
    private final List<Double> finalScaleY;

    /**
     * Costruttore del comando per deformare un gruppo di nodi.
     * @param nodesToStretch lista di nodi da deformare
     * @param origScaleX     scaleX originali di ciascun nodo
     * @param origScaleY     scaleY originali di ciascun nodo
     * @param finalScaleX    scaleX finali di ciascun nodo (dopo rilascio)
     * @param finalScaleY    scaleY finali di ciascun nodo (dopo rilascio)
     */
    public StretchGroupCommand(
            List<Node> nodesToStretch,
            List<Double> origScaleX,
            List<Double> origScaleY,
            List<Double> finalScaleX,
            List<Double> finalScaleY
    ) {
        this.nodesToStretch = nodesToStretch;
        this.origScaleX = origScaleX;
        this.origScaleY = origScaleY;
        this.finalScaleX = finalScaleX;
        this.finalScaleY = finalScaleY;
    }

    /**
     * Metodo che applica la deformazione (stretch) a ciascun nodo
     * della lista nodesToStretch, impostando le scale finali
     * finalScaleX e finalScaleY.
     */
    @Override
    public void execute() {
        for (int i = 0; i < nodesToStretch.size(); i++) {
            Node n = nodesToStretch.get(i);
            double fX = finalScaleX.get(i);
            double fY = finalScaleY.get(i);
            n.setScaleX(fX);
            n.setScaleY(fY);
        }
    }

    /**
     * Metodo che ripristina le scale originali origScaleX e origScaleY
     * per ciascun nodo della lista nodesToStretch.
     */
    @Override
    public void undo() {
        for (int i = 0; i < nodesToStretch.size(); i++) {
            Node n = nodesToStretch.get(i);
            double oX = origScaleX.get(i);
            double oY = origScaleY.get(i);
            n.setScaleX(oX);
            n.setScaleY(oY);
        }
    }
}
