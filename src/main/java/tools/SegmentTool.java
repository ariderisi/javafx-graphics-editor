package tools;

import javafx.scene.shape.Shape;
import newShape.LineAdapter;

/**
 * <p>
 * Classe che rappresenta lo strumento <b>segmento</b></p>
 * <p>
 * Estende la classe astratta Tool</p>
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class SegmentTool extends Tool {

    // Dato che questo strumento rappresenta un segmento, non ha parametri specifici
    // per la sua forma, ma può essere definito da due punti (x1, y1) e (x2, y2)
    // che sono già definiti nella classe Tool.

    /**
     * Metodo per settare le coordinate finali del segmento.
     *
     * @param x coordinata x del punto di partenza
     * @param y coordinata y del punto di partenza
     * @return una forma che rappresenta un LineAdapter
     */
    @Override
    public Shape setEndPoint(double x, double y) {
        this.xEnd = x;
        this.yEnd = y;

        return new LineAdapter(this.xStart, this.yStart, this.xEnd, this.yEnd);
    }
}