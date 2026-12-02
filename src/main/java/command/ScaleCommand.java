package command;

import javafx.scene.shape.Shape;
import newShape.NewShape;

/**
 * Classe che supporta nel ridimensionamento di una forma
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ScaleCommand implements Command {

    private final double fattoreDiScala;
    private final NewShape forma;

    /**
     * Crea una nuova istanza di ScaleCommand
     *
     * @param fattoreDiScala il fattore di scala
     * @param forma          la forma da ridimensionare
     */
    public ScaleCommand(double fattoreDiScala, Shape forma) {
        this.fattoreDiScala = fattoreDiScala;
        this.forma = (NewShape) forma;
    }

    @Override
    public void execute() {
        forma.newResize(fattoreDiScala);
    }

    @Override
    public void undo() {
        forma.newResize(1 / fattoreDiScala);
    }
}
