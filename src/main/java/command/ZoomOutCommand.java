package command;

import javafx.scene.Group;
import javafx.scene.transform.Scale;

/**
 * Classe che rappresenta un comando
 * concreto che applica uno zoom out (riduzione).
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ZoomOutCommand implements Command {

    private final Group group;

    /**
     * Crea una nuova istanza di ZoomOutCommand
     *
     * @param group Object che contiene le forme
     */
    public ZoomOutCommand(Group group) {
        this.group = group;
    }

    /**
     * Esegue lo zoom out riducendo del 10% la dimensione del contenuto visivo.
     */
    @Override
    public void execute() {
        Scale scale = new Scale(0.9, 0.9, 0.0, 0.0);
        this.group.getTransforms().add(scale);
    }

    /**
     * Annulla lo zoom out ripristinando (approssimativamente) la dimensione
     * originale.
     */
    @Override
    public void undo() {
        Scale scale = new Scale(1.1, 1.1, 0.0, 0.0);
        this.group.getTransforms().add(scale);
    }
}
