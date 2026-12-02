package command;

import javafx.scene.Group;
import javafx.scene.shape.Shape;

/**
 * Classe che rappresenta un comando concreto che sposta una
 * forma (Shape) sullo sfondo.
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class GoBackgroundCommand implements Command {

    private final Group group;
    private final Shape forma;
    private final int indice;

    /**
     * Crea una nuova istanza di GoBackgroundCommand
     *
     * @param group Object che contiene le forme
     * @param forma la forma da spostare sullo sfondo
     */
    public GoBackgroundCommand(Group group, Shape forma) {
        this.group = group;
        this.forma = forma;
        this.indice = group.getChildren().indexOf(forma);
    }

    /**
     * Esegue il comando spostando la forma sullo sfondo. Utilizza il metodo
     * toBack() per cambiare l'ordine di rendering.
     */
    @Override
    public void execute() {
        this.forma.toBack();
    }

    /**
     * Annulla il comando ripristinando la posizione originale della forma
     * all'interno del gruppo.
     */
    @Override
    public void undo() {
        this.group.getChildren().remove(this.forma);
        this.group.getChildren().add(this.indice, this.forma);
    }
}
