package command;

import javafx.scene.Group;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Shape;

/**
 * Classe che configura una nuova forma impostandone il colore del
 * bordo, il colore di riempimento e lo stile della linea.
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class AddCommand implements Command {

    private final Group group;
    private final Paint coloreBordo;
    private final Paint coloreInterior;
    private final Shape nuovaForma;

    /**
     * Crea una nuova istanza di AddCommand
     *
     * @param group          Object contiene la forma
     * @param coloreBordo    rappresenta il colore del bordo della forma
     * @param coloreInterior rappresenta il colore di riempimento della forma
     * @param nuovaForma     contiene la forma da aggiungere
     */
    public AddCommand(Group group, Paint coloreBordo, Paint coloreInterior, Shape nuovaForma) {
        this.group = group;
        this.coloreBordo = coloreBordo;
        this.coloreInterior = coloreInterior;
        this.nuovaForma = nuovaForma;
    }

    @Override
    public void execute() {
        this.nuovaForma.getStrokeDashArray().clear();  // Sostituisce la linea tratteggiata con la linea continua
        this.nuovaForma.setStroke(this.coloreBordo);
        this.nuovaForma.setFill(this.coloreInterior);
    }

    // Rimuove la forma appena aggiunta
    @Override
    public void undo() {
        this.group.getChildren().remove(this.nuovaForma);
    }
}
