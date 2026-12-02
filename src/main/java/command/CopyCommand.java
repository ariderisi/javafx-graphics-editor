package command;

import functionality.Box;
import javafx.scene.shape.Shape;

/**
 * Classe che supporta nella copia di una forma
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class CopyCommand implements Command {

    private final Box box;
    private final Shape newCopiata;
    private final Shape oldCopiata;

    /**
     * Crea una nuova istanza di CopyCommand
     *
     * @param clipboard  che supporta nel fare la copia della forma
     * @param newCopiata la forma che deve essere copiata
     */
    public CopyCommand(Box clipboard, Shape newCopiata) {
        this.box = clipboard;
        this.newCopiata = newCopiata;
        this.oldCopiata = clipboard.getCopiedShape();
    }

    @Override
    public void execute() {
        this.box.copy(newCopiata);
    }

    @Override
    public void undo() {
        if (this.oldCopiata != null) {
            this.box.copy(this.oldCopiata); // ripristina la vecchia forma copiata
        } else {
            this.box.clearClipboard(); // svuota la clipboard se prima non c'era nulla
        }
    }

}
