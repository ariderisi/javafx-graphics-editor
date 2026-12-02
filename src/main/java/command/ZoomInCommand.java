package command;

import javafx.scene.Group;
import javafx.scene.transform.Scale;

/**
 * Classe che rappresenta un comando concreto
 * che applica uno zoom in (ingrandimento).
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ZoomInCommand implements Command {

    private final Group group;

    /**
     * Crea una nuova istanza di ZoomInCommand
     *
     * @param group Object che contiene le forme
     */
    public ZoomInCommand(Group group) {
        this.group = group;
    }

    /**
     * Esegue lo zoom aumentando del 10% la dimensione del contenuto visivo.
     */
    @Override
    public void execute() {
        Scale scale = new Scale(1.1, 1.1, 0.0, 0.0);
        this.group.getTransforms().add(scale);
    }

    /**
     * Annulla lo zoom in riducendo del 10% la dimensione, compensando l'aumento
     * precedente.
     */
    @Override
    public void undo() {
        Scale scale = new Scale(0.9, 0.9, 0.0, 0.0);
        this.group.getTransforms().add(scale);
    }
}
