package command;

import javafx.scene.Group;
import javafx.scene.shape.Shape;

/**
 * Classe che rappresenta un comando concreto che
 * sposta una forma in primo piano.
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class GoFrontCommand implements Command {

    private final Group group;
    private final Shape forma;
    private final int indice;

    /**
     * Crea una nuova istanza di GoFrontCommand
     *
     * @param group Object che contiene la forma
     * @param forma la forma da portare in primo piano
     */
    public GoFrontCommand(Group group, Shape forma) {
        this.group = group;
        this.forma = forma;
        this.indice = group.getChildren().indexOf(forma);
    }

    /**
     * Esegue il comando, portando la forma in primo piano.
     */
    @Override
    public void execute() {
        this.forma.toFront();
    }

    /**
     * Annulla il comando, ripristinando la forma alla sua posizione originale
     * all'interno della lista dei figli del gruppo.
     */
    @Override
    public void undo() {
        this.group.getChildren().remove(this.forma);
        this.group.getChildren().add(this.indice, this.forma);
    }
}
