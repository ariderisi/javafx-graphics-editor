package tools;

import javafx.scene.shape.Shape;
import newShape.EllipseAdapter;

import static java.lang.Math.abs;

/**
 * <p>
 * Classe che rappresenta lo strumento <b>ellisse</b></p>
 * <p>
 * Estende la classe astratta Tool</p>
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class EllipseTool extends Tool {

    //# Parametri dell'ellisse
    private double radiusX; //# raggio sull'asse x
    private double radiusY; //# raggio sull'asse y

    /**
     * Metodo per settare le coordinate finali dell'ellisse.
     *
     * @param x coordinata x del punto di partenza
     * @param y coordinata y del punto di partenza
     * @return una forma che rappresenta un MyEllipse
     */
    @Override
    public Shape setEndPoint(double x, double y) {

        this.xEnd = x;
        this.yEnd = y;
        this.radiusX = abs(xStart - xEnd);
        this.radiusY = abs(yStart - yEnd);
        return new EllipseAdapter(this.xStart, this.yStart, this.radiusX, this.radiusY);
    }

    public double getRadiusX() {
        return radiusX;
    }

    public void setRadiusX(double radiusX) {
        this.radiusX = radiusX;
    }

    public double getRadiusY() {
        return radiusY;
    }

    public void setRadiusY(double radiusY) {
        this.radiusY = radiusY;
    }

}
