package command;

import functionality.Box;
import javafx.scene.shape.Shape;

/**
 * Classe che supporta nell'operazione "taglia" di una forma
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class CutCommand implements Command {

    private final Box box;
    private final Shape forma; // La forma che deve essere tagliata
    private int posizioneOriginale; // posizione della forma prima del taglio

    /**
     * Crea una nuova istanza di CutCommand
     *
     * @param box   che supporta nel fare il taglio della forma
     * @param forma la forma che deve essere tagliata
     */
    public CutCommand(Box box, Shape forma) {
        this.box = box;
        this.forma = forma;
    }

    @Override
    public void execute() {
        // Salva l’indice originale della forma prima di tagliarla
        posizioneOriginale = box.getShapes().indexOf(forma);
        this.box.cut(forma);
    }


    @Override
    public void undo() {
        // Reinserisce la forma originale nella posizione originale
        box.insertShapeAt(forma, posizioneOriginale);
    }

}
