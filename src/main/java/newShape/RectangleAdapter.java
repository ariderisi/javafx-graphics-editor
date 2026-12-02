package newShape;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

import static java.lang.Math.abs;

/**
 * La classe RectangleAdapter:
 * <ul>
 * <li>Rappresenta la forma <b>rettangolo</b>
 * <li>Estende la classe Rectangle di <i>JavaFX</i>
 * <li>Implementa l'interfaccia NewShape
 * </ul>
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class RectangleAdapter extends Rectangle implements NewShape {

    //# Parametri del rettangolo
    private double base;
    private double altezza;
    private double rotationAngle = 0;


    // ***********************************************************************
    // Il rettangolo a differenza dell'ellisse non ha bisogno di un centro, ma
    // solo di una base e un'altezza -> infatti si parte da un punto fisso per
    // crearlo. Durante il drag del mouse, serve sapere da dove si è partiti
    // ***********************************************************************


    /**
     * Crea una nuova istanza di RectangleAdapter con i <b>parametri
     * specificati</b>
     *
     * @param d  coordinata orizzontale del punto di partenza
     * @param d1 coordinata verticale del punto di partenza
     * @param d2 base del rettangolo
     * @param d3 altezza del rettangolo
     */
    public RectangleAdapter(double d, double d1, double d2, double d3) {
        super(d, d1, d2, d3);
        this.base = d;
        this.altezza = d1;
    }

    /**
     * Creates a new instance of Rectangle with the given position and size.
     *
     * @param d           coordinata orizzontale del punto di partenza
     * @param d1          coordinata verticale del punto di partenza
     * @param d2          base del rettangolo
     * @param d3          altezza del rettangolo
     * @param fill        colore di riempimento del rettangolo
     * @param stroke      colore del bordo del rettangolo
     * @param strokeWidth la larghezza del bordo del rettangolo
     */
    public RectangleAdapter(double d, double d1, double d2, double d3,
                            Paint fill, Paint stroke, double strokeWidth) {
        this(d, d1, d2, d3);
        this.setFill(fill);
        this.setStroke(stroke);
        this.setStrokeWidth(strokeWidth);
    }

    /**
     * Metodo che restituisce la rappresentazione <i>in stringa</i> del
     * rettangolo
     *
     * @return Stringa che rappresenta l'ellisse
     */
    @Override
    public String toString() {
        return "Rectangle;"
                + this.getX() + ";"
                + this.getY() + ";"
                + this.getWidth() + ";"
                + this.getHeight() + ";"
                + this.getFill() + ";"
                + this.getStroke() + ";"
                + this.getStrokeWidth() + ";"
                + this.getRotate();
    }

    public static Rectangle stringToRectangle(String string) {
        String[] values = string.split(";");
        RectangleAdapter r = new RectangleAdapter(Double.parseDouble(values[0]),
                Double.parseDouble(values[1]),
                Double.parseDouble(values[2]),
                Double.parseDouble(values[3]),
                Paint.valueOf(values[4]),
                Paint.valueOf(values[5]),
                Double.parseDouble(values[6]));
        r.setRotate(Double.parseDouble(values[7]));
        return r;
    }

    /**
     * Metodo per spostare il rettangolo
     * <p>
     * Sposta il rettangolo in una nuova posizione specificata dalle coordinate
     * (x, y). Il metodo aggiorna le coordinate del rettangolo e imposta la sua
     * posizione in base ai nuovi valori di x e y.
     * </p>
     *
     * @param x nuova coordinata x del rettangolo
     * @param y nuova coordinata y del rettangolo
     */
    @Override
    public void move(double x, double y) {
        // Qui x e y sono le coordinate TOP‐LEFT che ricevi dal controller.
        // Blocca X ≥ 0 e Y ≥ 0 in modo che il rettangolo non esca dal bordo.
        double newX = Math.max(0, x);
        double newY = Math.max(0, y);

        this.setX(newX);
        this.setY(newY);
        this.base = newX;
        this.altezza = newY;
    }

    /**
     * Method that allows you to stretch the rectangle.
     *
     * @param x coordinate of the horizontal axis.
     * @param y coordinate of the vertical axis.
     */
    @Override
    public void stretch(double x, double y) {
        super.setHeight(abs(this.altezza - y));
        super.setWidth(abs(this.base - x));

        if (this.base < x) {
            x = this.base;
        }
        if (this.altezza < y) {
            y = this.altezza;
        }

        super.setX(x);
        super.setY(y);
    }

    /**
     * Metodo per ridimensionare il rettangolo scalando le sue dimensioni
     * secondo il fattore di ridimensionamento <i>r</i>.
     *
     * @param r fattore di ridimensionamento
     */
    @Override
    public void newResize(double r) {
        this.setHeight(this.getHeight() * r);
        this.setWidth(this.getWidth() * r);

    }

    /**
     * Metodo che aiuta a ruotare il rettangolo
     *
     * @param r angolo in gradi
     */
    @Override
    public void rotate(double r) {
        this.setRotate(r);
    }

    @Override
    public double getRotationAngle() {
        return this.rotationAngle;
    }

    @Override
    public void setRotationAngle(double rotationAngle) {
        this.rotationAngle = rotationAngle;
        this.rotate(rotationAngle);
    }

    /**
     * Metodo per specchiare verticalmente
     */
    @Override
    public void mirrorVertical() {
        this.setRotationAngle(-this.getRotate());
    }

    /**
     * Metodo per specchiare orizzontalmente
     */
    @Override
    public void mirrorHorizontal() {
        this.setRotationAngle(180 - this.getRotate());
    }

    /**
     * Metodo usato per spostare di un parametro s il rettangolo dopo il paste
     * <p>
     * Sposta il rettangolo di una distanza specificata da s lungo le direzioni
     * x e y. Il metodo aggiorna le coordinate del rettangolo in modo che venga
     * incollato in una nuova posizione senza sovrapporsi all'originale.
     * </p>
     *
     * @param r distanza da spostare
     */
    @Override
    public void moveOffset(double r) {
        this.move(this.getX() + r, this.getY() + r);
    }

    /**
     * Restituisce una rappresentazione in stringa personalizzata del rettangolo.
     * Il formato è: {@code rectangle;x;y;width;height;fill;stroke;strokeWidth}
     *
     * @return stringa che rappresenta il rettangolo con i suoi attributi principali
     */
    @Override
    public String toCustomString() {
        return String.format("rectangle;%f;%f;%f;%f;%s;%s;%f",
                getX(), getY(), getWidth(), getHeight(),
                getFill().toString(),
                getStroke() != null ? getStroke().toString() : "null",
                getStrokeWidth());
    }


    /**
     * Crea un oggetto RectangleAdapter a partire da una stringa formattata.
     * Il formato atteso è: {@code rectangle;x;y;width;height;fill;stroke;strokeWidth}
     *
     * @param s la stringa da cui ricavare il rettangolo
     * @return un nuovo oggetto RectangleAdapter con i parametri specificati
     */
    public static RectangleAdapter fromCustomString(String s) {
        String[] p = s.split(";");
        // Crea il rettangolo usando le coordinate e le dimensioni
        RectangleAdapter r = new RectangleAdapter(
                Double.parseDouble(p[1].replace(",", ".")),
                Double.parseDouble(p[2].replace(",", ".")),
                Double.parseDouble(p[3].replace(",", ".")),
                Double.parseDouble(p[4].replace(",", "."))
        );
        // Imposta il colore di riempimento
        r.setFill(javafx.scene.paint.Color.web(p[5].replace("0x", "#")));

        // Se sono presenti stroke e strokeWidth, li imposta
        if (p.length > 6) {
            r.setStroke(javafx.scene.paint.Color.web(p[6].replace("0x", "#")));
            r.setStrokeWidth(Double.parseDouble(p[7].replace(",", ".")));
        }
        return r;
    }

}
