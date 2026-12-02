package tools;

import javafx.scene.shape.Shape;
import newShape.RectangleAdapter;

import static java.lang.Math.abs;

/**
 * <p>
 * Classe che rappresenta lo strumento <b>rettangolo</b></p>
 * <p>
 * Estende la classe astratta Tool</p>
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class RectangleTool extends Tool {

    //# Parametri del rettangolo
    private double altezza;
    private double base;

    /**
     * Metodo per settare le coordinate finali del rettangolo.
     *
     * @param x coordinata x del punto di partenza
     * @param y coordinata y del punto di partenza
     * @return una forma che rappresenta un MyRectangle
     */
    @Override
    public Shape setEndPoint(double x, double y) {

        this.xEnd = x;
        this.yEnd = y;
        this.base = abs(xStart - xEnd);
        this.altezza = abs(yStart - yEnd);
        if (xStart > xEnd) {
            double t = xStart;
            xStart = xEnd;
            xEnd = t;
        }
        if (yStart > yEnd) {
            double t = yStart;
            yStart = yEnd;
            yEnd = t;
        }

        return new RectangleAdapter(this.xStart, this.yStart, this.base, this.altezza);
    }

    public double getHeight() {
        return altezza;
    }

    public void setHeight(double height) {
        this.altezza = height;
    }

    public double getWidth() {
        return base;
    }

    public void setWidth(double width) {
        this.base = width;
    }

}
