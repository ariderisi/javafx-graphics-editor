package tools;

import javafx.scene.shape.Shape;
import newShape.NewShape;

/**
 * <p>
 * Questa classe astratta ha il compito di <b>specializzare <i>ulteriormente</i></b>
 * il concetto di Tool, aggiungendo una forma (Shape) su cui eseguire le operazioni.
 * </p>
 * <p>
 * Specializza Tool per lavorare su oggetti ESISTENTI
 * </p>
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public abstract class ShapeTool extends Tool {

    // Si è deciso di utilizzare protected per la shape, in modo da poterla
    // utilizzare anche nelle classi derivate
    protected NewShape shape;

    // Metodi per ottenere e impostare la forma
    public NewShape getShape() {
        return shape;
    }

    public void setShape(Shape shape) {
        this.shape = (NewShape) shape;
    }

}
