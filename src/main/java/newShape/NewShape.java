package newShape;

import javafx.scene.shape.Shape;

/**
 * Interfaccia per la creazione di forme geometriche
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public interface NewShape {
    /**
     * <p>
     * Metodo per spostare la forma selezionata</p>
     *
     * @param x coordinata x
     * @param y coordinata y
     */
    void move(double x, double y);

    void stretch(double x, double y);

    /**
     * Metodo per ridimensionare la figura
     *
     * @param r fattore di ridimensionamento
     */
    void newResize(double r);

    void rotate(double r);

    double getRotationAngle();

    void setRotationAngle(double rotationAngle);

    void mirrorVertical();

    void mirrorHorizontal();

    /**
     * Sposta la figura di una distanza specificata dopo un'operazione di incolla (paste).
     * <p>
     * Questo metodo viene utilizzato per evitare che la figura incollata si sovrapponga
     * esattamente a quella originale, applicando uno spostamento di offset.
     * </p>
     *
     * @param r distanza di offset da applicare alla figura dopo il paste
     */
    void moveOffset(double r);

    /**
     * Riceve una stringa serializzata nel formato {@code "TIPO;parametri..."}
     * (ad esempio {@code "RECTANGLE;10;20;30;40;red;black;2;0"}) che contiene tutte
     * le informazioni necessarie per ricostruire una figura geometrica.
     * <p>
     * Divide la stringa in due parti:
     * <ul>
     *   <li>values[0]: tipo della forma (es. RECTANGLE, ELLIPSE, ecc.)</li>
     *   <li>values[1]: parametri specifici della forma</li>
     * </ul>
     * In base al tipo, richiama il metodo di deserializzazione appropriato per
     * ricostruire l'oggetto {@link Shape} corrispondente.
     * </p>
     *
     * @param formatString stringa serializzata della figura
     * @return un oggetto {@link Shape} che rappresenta la figura deserializzata,
     * oppure {@code null} se il tipo non è riconosciuto
     */
    static Shape stringToShape(String formatString) {
        String[] values = formatString.split(";", 2);
        switch (values[0].toUpperCase()) {
            case "RECTANGLE":
                return RectangleAdapter.stringToRectangle(values[1]);
            case "ELLIPSE":
                return EllipseAdapter.stringToEllipse(values[1]);
            case "LINE":
                return LineAdapter.stringToLine(values[1]);
            case "POLYGON":
                return PolygonAdapter.stringToPolygon(values[1]);
            case "TEXT":
                return TextAdapter.stringToText(values[1]);
            default:
                return null;
        }
    }

    String toCustomString();

    /**
     * Ricostruisce un oggetto {@code NewShape} a partire da una stringa serializzata personalizzata.
     * <p>
     * La stringa deve iniziare con il tipo della forma (ad esempio
     * "rectangle", "ellipse", ecc.),
     * seguito dai parametri specifici separati da punto e virgola,
     * come prodotto dal metodo {@link #toCustomString()}.
     * </p>
     *
     * @param s la stringa serializzata della forma
     * @return un oggetto {@code NewShape} corrispondente alla stringa fornita
     * @throws IllegalArgumentException se il tipo di forma non è valido o non supportato
     */
    static NewShape fromCustomString(String s) {
        String[] parts = s.split(";");
        switch (parts[0]) {
            case "rectangle":
                return RectangleAdapter.fromCustomString(s);
            case "ellipse":
                return EllipseAdapter.fromCustomString(s);
            case "line":
                return LineAdapter.fromCustomString(s);
            case "polygon":
                return PolygonAdapter.fromCustomString(s);
            case "text":
                return TextAdapter.fromCustomString(s);
            default:
                throw new IllegalArgumentException("Tipo forma non valido: " + parts[0]);
        }
    }
}
