package command;

import javafx.scene.shape.Shape;
import tools.ShapeTool;

/**
 * Classe che permette di fare azioni su una forma.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ObjectToolCommand implements Command {

    private final double oldX;
    private final double oldY;
    private final double newX;
    private final double newY;
    private final ShapeTool strumento;
    private final Shape forma;

    /**
     * Costruttore che crea una nuova istanza di ObjectToolCommand.
     *
     * @param oldX      coordinata x del punto iniziale
     * @param oldY      coordinata y del punto iniziale
     * @param newX      coordinata x del punto finale
     * @param newY      coordinata y del punto finale
     * @param strumento strumento da utilizzare
     * @param forma     forma da disegnare
     */
    public ObjectToolCommand(double oldX, double oldY, double newX, double newY, ShapeTool strumento, Shape forma) {
        this.oldX = oldX;
        this.oldY = oldY;
        this.newX = newX;
        this.newY = newY;
        this.strumento = strumento;
        this.forma = forma;
    }

    @Override
    public void execute() {
        strumento.setShape(forma);
        strumento.setEndPoint(newX, newY);
    }

    @Override
    public void undo() {this.strumento.setEndPoint(this.oldX, this.oldY);}

}
