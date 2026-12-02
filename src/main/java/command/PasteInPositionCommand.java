package command;

import functionality.Box;
import javafx.scene.Group;
import javafx.scene.shape.Shape;

/**
 * Classe che supporta l'operazione di "incolla" di una
 * forma nella posizione specificata.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class PasteInPositionCommand implements Command {

    private final Group group;
    private final Box box;
    private Shape formaIncollata;
    private final double x;
    private final double y; 

    /**
     * Crea una nuova istanza di PasteInPositionCommand.
     *
     * @param group il gruppo a cui aggiungere la forma
     * @param box   il box contenente la forma da incollare
     * @param x     coordinata x dove incollare la forma
     * @param y     coordinata y dove incollare la forma
     */
    public PasteInPositionCommand(Group group, Box box, double x, double y) {
        this.box = box;
        this.group = group;
        this.x = x;
        this.y = y;
    }

    @Override
    public void execute() {
        this.formaIncollata = this.box.paste(x, y);
    }

    @Override
    public void undo() {
        this.group.getChildren().remove(this.formaIncollata);
    }

}
