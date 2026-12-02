package tools;

import javafx.geometry.Bounds;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Shape;

/**
 * Classe che implementa lo stretch di una forma,
 * bloccando gli endpoint all’interno dei confini del pane genitore.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class StretchTool extends ShapeTool {

    // il pane in cui limitare la shape
    private Pane parentPane;

    /**
     * Il controller chiama questo per fornire l'area di disegno
     */
    public void setParentPane(Pane pane) {
        this.parentPane = pane;
    }

    /**
     * Ritorna una forma con le componenti modificate (dovute allo
     * stretch), ma bloccando gli endpoint entro i limiti di parentPane.
     *
     * @param x coordinata x del punto di partenza
     * @param y coordinata y del punto di partenza
     * @return la forma con le componenti modificate (dovute allo stretch)
     */
    @Override
    public Shape setEndPoint(double x, double y) {
        if (this.shape != null && parentPane != null) {
            // cast del NewShape a JavaFX Shape
            Shape fxShape = (Shape) super.shape;
            // prendo i bounds dalla shape JavaFX
            Bounds b = fxShape.getBoundsInParent();

            double paneW = parentPane.getWidth();
            double paneH = parentPane.getHeight();

            // clamp degli endpoint in [0, paneW] e [0, paneH]
            double clampedX = Math.min(Math.max(0, x), paneW);
            double clampedY = Math.min(Math.max(0, y), paneH);

            // eseguo lo stretch sui valori limitati
            super.shape.stretch(clampedX, clampedY);
        } else {
            // fallback al vecchio comportamento
            assert super.shape != null;
            super.shape.stretch(x, y);
        }
        // ritorno l’adapter come JavaFX Shape
        return (Shape) super.shape;
    }
}
