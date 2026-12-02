package command;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Shape;

/**
 * Classe che supporta nella scelta del colore del bordo
 * di una forma
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class ChangeBorderColorCommand implements Command {

    private final Shape forma;
    private final Paint oldBordo;
    private final Paint newBordo;

    /**
     * Crea una nuova istanza di ChangeBorderColorCommand
     *
     * @param forma    che rappresenta la forma su cui vengono applicati i
     *                 cambiamenti
     * @param newBordo che rappresenta il colore del nuovo bordo
     */
    public ChangeBorderColorCommand(Shape forma, Paint newBordo) {
        this.forma = forma;
        this.oldBordo = forma.getStroke();
        this.newBordo = newBordo;
    }

    @Override
    public void execute() {
        forma.setStroke(newBordo);
    }

    @Override
    public void undo() {
        this.forma.setStroke(this.oldBordo); // Ripristina il vecchio bordo
    }
}
