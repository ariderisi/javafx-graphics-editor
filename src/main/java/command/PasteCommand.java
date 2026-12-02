package command;

import functionality.Box;
import javafx.scene.Group;
import javafx.scene.shape.Shape;

/**
 * Classe che supporta l'operazione di "incolla" di una forma nella
 * sua posizione originale salvata.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class PasteCommand implements Command {

    private final Group group;
    private final Box box;
    private Shape formaIncollata;

    /**
     * Crea una nuova istanza di PasteCommand
     *
     * @param group il gruppo a cui aggiungere la forma
     * @param box   il box contenente la forma da incollare
     */
    public PasteCommand(Group group, Box box) {
        this.box = box;
        this.group = group;
    }

    @Override
    public void execute() {
        this.formaIncollata = this.box.paste();
    }

    @Override
    public void undo() {
        this.group.getChildren().remove(this.formaIncollata);
    }
}
