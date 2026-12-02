package command;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Shape;

/**
 * Classe che supporta nella scelta del colore del
 * riempimento di una forma
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class ChangeInteriorColorCommand implements Command {

    private final Shape forma;
    private final Paint oldInterior;
    private final Paint newInterior;

    /**
     * Crea una nuova istanza di ChangeInteriorColorCommand
     *
     * @param forma       che rappresenta la forma su cui vengono applicati i
     *                    cambiamenti
     * @param newInterior che rappresenta il colore del nuovo riempimento
     */
    public ChangeInteriorColorCommand(Shape forma, Paint newInterior) {
        this.forma = forma;
        this.oldInterior = forma.getFill();
        this.newInterior = newInterior;
    }

    @Override
    public void execute() {
        forma.setFill(newInterior);
    }

    @Override
    public void undo() {
        this.forma.setFill(this.oldInterior); // Ripristina il vecchio riempimento

    }
}
