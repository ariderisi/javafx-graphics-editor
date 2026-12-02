package newShape;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Ellipse;

import static java.lang.Math.abs;

/**
 * La classe EllipseAdapter:
 * <ul>
 * <li>Rappresenta la forma <b>ellisse</b>
 * <li>Estende la classe Ellipse di <i>JavaFX</i>
 * <li>Implementa l'interfaccia NewShape
 * </ul>
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class EllipseAdapter extends Ellipse implements NewShape {

    private double rotationAngle = 0;

    /**
     * Crea un'istanza di Ellipse con la posizione e le dimensioni specificate.
     *
     * @param d  la posizione orizzontale del centro dell'ellisse in pixel
     * @param d1 la posizione verticale del centro dell'ellisse in pixel
     * @param d2 il raggio orizzontale dell'ellisse in pixel
     * @param d3 il raggio verticale dell'ellisse in pixel
     */
    public EllipseAdapter(double d, double d1, double d2, double d3) {
        super(d, d1, d2, d3);
    }

    /**
     * Crea un'istanza di {@code EllipseAdapter} con posizione, dimensioni e stile specificati.
     *
     * @param d           coordinata X del centro dell'ellisse in pixel
     * @param d1          coordinata Y del centro dell'ellisse in pixel
     * @param d2          raggio orizzontale dell'ellisse in pixel
     * @param d3          raggio verticale dell'ellisse in pixel
     * @param fill        colore di riempimento dell'ellisse
     * @param stroke      colore del bordo dell'ellisse
     * @param strokeWidth spessore del bordo dell'ellisse
     */
    public EllipseAdapter(double d, double d1, double d2, double d3,
                          Paint fill, Paint stroke, double strokeWidth) {
        this(d, d1, d2, d3);
        this.setFill(fill);
        this.setStroke(stroke);
        this.setStrokeWidth(strokeWidth);
    }

    /**
     * Restituisce una rappresentazione testuale dell'ellisse,
     * serializzando tutte le sue proprietà principali.
     *
     * @return una stringa che rappresenta l'ellisse con centro,
     * raggi, colori, spessore bordo e rotazione
     */
    @Override
    public String toString() {
        return "Ellipse;"
                + this.getCenterX() + ";"
                + this.getCenterY() + ";"
                + this.getRadiusX() + ";"
                + this.getRadiusY() + ";"
                + this.getFill() + ";"
                + this.getStroke() + ";"
                + this.getStrokeWidth() + ";"
                + this.getRotate();
    }

    /**
     * Metodo usato per trasformare una stringa in un oggetto Ellipse
     *
     * @param string stringa da trasformare
     * @return un oggetto Ellipse
     */
    public static Ellipse stringToEllipse(String string) {
        String[] values = string.split(";");
        EllipseAdapter e = new EllipseAdapter(Double.parseDouble(values[0]),
                Double.parseDouble(values[1]),
                Double.parseDouble(values[2]),
                Double.parseDouble(values[3]),
                Paint.valueOf(values[4]),
                Paint.valueOf(values[5]),
                Double.parseDouble(values[6]));
        e.setRotate(Double.parseDouble(values[7]));
        return e;
    }

    /**
     * Sposta l'ellisse alle nuove coordinate del centro specificate.
     * Se il nuovo centro porterebbe l'ellisse a uscire dai bordi superiori o sinistri
     * (ovvero se centerX - raggioX < 0 o centerY - raggioY < 0), la posizione viene
     * corretta per mantenere l'ellisse all'interno dell'area positiva.
     *
     * @param x nuova coordinata X del centro dell'ellisse
     * @param y nuova coordinata Y del centro dell'ellisse
     */
    @Override
    public void move(double x, double y) {
        // Qui x e y sono i nuovi CENTER‐X/Y che il controller vuole assegnare.
        // Calcola il raggio in X e in Y (getRadiusX/Y), poi impedisci che
        // (centerX – raggioX) < 0 o (centerY – raggioY) < 0.
        double rX = getRadiusX();
        double rY = getRadiusY();

        double newCenterX = x;
        double newCenterY = y;

        // blocco bordo sinistro: CENTER_X – rX >= 0
        if (newCenterX - rX < 0) {
            newCenterX = rX;
        }
        // blocco bordo superiore: CENTER_Y – rY >= 0
        if (newCenterY - rY < 0) {
            newCenterY = rY;
        }

        this.setCenterX(newCenterX);
        this.setCenterY(newCenterY);
    }

    /**
     * Metodo che permette di stretchare l'ellisse
     *
     * @param x coordinata dell'asse orizzontale
     * @param y coordinata dell'asse verticale
     */
    @Override
    public void stretch(double x, double y) {
        double centerX = super.getCenterX();
        double centerY = getCenterY();

        super.setRadiusX(abs(centerX - x));
        super.setRadiusY(abs(centerY - y));
    }

    /**
     * Metodo che permette di ridimensionare l'ellisse
     *
     * @param r fattore di ridimensionamento
     */
    @Override
    public void newResize(double r) {
        this.setRadiusX(this.getRadiusX() * r);
        this.setRadiusY(this.getRadiusY() * r);
    }

    /**
     * Metodo che aiuta a ruotare l'ellisse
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

    @Override
    public void moveOffset(double r) {
        this.move(this.getCenterX() + r, this.getCenterY() + r);
    }

    /**
     * Restituisce una rappresentazione personalizzata dell'ellisse,
     * serializzando le sue proprietà principali in una stringa.
     * Il formato prodotto è:
     * {@code "ellipse;centerX;centerY;radiusX;radiusY;fill;stroke;strokeWidth"}
     *
     * @return una stringa che rappresenta l'ellisse in formato personalizzato
     */
    @Override
    public String toCustomString() {
        return String.format("ellipse;%f;%f;%f;%f;%s;%s;%f",
                getCenterX(), getCenterY(), getRadiusX(), getRadiusY(),
                getFill().toString(),
                getStroke() != null ? getStroke().toString() : "null",
                getStrokeWidth());
    }


    /**
     * Converte una stringa custom in un oggetto {@code EllipseAdapter}.
     * <p>
     * La stringa deve essere nel formato prodotto da {@link #toCustomString()}, ovvero:
     * {@code "ellipse;centerX;centerY;radiusX;radiusY;fill;stroke;strokeWidth"}
     * </p>
     * <ul>
     *   <li>{@code centerX}: coordinata X del centro</li>
     *   <li>{@code centerY}: coordinata Y del centro</li>
     *   <li>{@code radiusX}: raggio orizzontale</li>
     *   <li>{@code radiusY}: raggio verticale</li>
     *   <li>{@code fill}: colore di riempimento</li>
     *   <li>{@code stroke}: colore del bordo</li>
     *   <li>{@code strokeWidth}: spessore del bordo</li>
     * </ul>
     *
     * @param s la stringa da convertire
     * @return un oggetto {@code EllipseAdapter} con le proprietà impostate secondo la stringa
     * @throws NumberFormatException          se i valori numerici non sono validi
     * @throws ArrayIndexOutOfBoundsException se la stringa non contiene abbastanza parametri
     */
    public static EllipseAdapter fromCustomString(String s) {
        String[] p = s.split(";");
        // Parsing delle coordinate e dei raggi
        EllipseAdapter e = new EllipseAdapter(
                Double.parseDouble(p[1].replace(",", ".")),
                Double.parseDouble(p[2].replace(",", ".")),
                Double.parseDouble(p[3].replace(",", ".")),
                Double.parseDouble(p[4].replace(",", "."))
        );
        // Imposta il colore di riempimento
        e.setFill(javafx.scene.paint.Color.web(p[5].replace("0x", "#")));

        // Se presenti, imposta colore e spessore del bordo
        if (p.length > 6) {
            e.setStroke(javafx.scene.paint.Color.web(p[6].replace("0x", "#")));
            e.setStrokeWidth(Double.parseDouble(p[7].replace(",", ".")));
        }

        return e;
    }
}
