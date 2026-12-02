package command;

import javafx.scene.Group;
import javafx.scene.shape.Shape;

/**
 * Classe che supporta nell'operazione di "elimina" di una forma
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class DeleteCommand implements Command {

    private final Shape forma;
    private final Group group;

    /**
     * Crea una nuova istanza di DeleteCommand
     *
     * @param group il gruppo da cui eliminare la forma
     * @param forma la forma da eliminare
     */
    public DeleteCommand(Group group, Shape forma) {
        this.group = group;
        this.forma = forma;
    }

    @Override
    public void execute() {
        if (forma != null) {
            group.getChildren().remove(forma);
        }
    }

    /**
     * Metodo che ripristina la forma precedentemente eliminata
     */
    @Override
    public void undo() {this.group.getChildren().add(this.forma);}
}
