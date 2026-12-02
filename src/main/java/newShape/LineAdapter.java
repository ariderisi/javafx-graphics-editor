package newShape;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Line;

/**
 * La classe LineAdapter:
 * <ul>
 * <li>Rappresenta la forma <b>segmento</b>
 * <li>Estende la classe Segment di <i>JavaFX</i>
 * <li>Implementa l'interfaccia NewShape
 * </ul>
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class LineAdapter extends Line implements NewShape {
    //# Parametri del segmento

    private double x;
    private double y;
    private double rotationAngle = 0;

    /**
     * Crea una nuova istanza di LineAdapter con i punti di inizio e fine
     * specificati.
     *
     * @param d  coordinata orizzontale del punto iniziale del segmento
     * @param d1 coordinata verticale del punto iniziale del segmento
     * @param d2 coordinata orizzontale del punto finale del segmento
     * @param d3 coordinata verticale del punto finale del segmento
     */
    public LineAdapter(double d, double d1, double d2, double d3) {
        super(d, d1, d2, d3);
        this.x = d2 - d;
        this.y = d3 - d1;
    }

    /**
     * Crea una nuova istanza di LineAdapter
     *
     * @param d           coordinata orizzontale del punto iniziale del segmento
     * @param d1          coordinata verticale del punto iniziale del segmento
     * @param d2          coordinata orizzontale del punto finale del segmento
     * @param d3          coordinata verticale del punto finale del segmento
     * @param stroke      colore del bordo della linea.
     * @param strokeWidth spessore del bordo della linea.
     */
    public LineAdapter(double d, double d1, double d2, double d3, Paint stroke, double strokeWidth) {
        this(d, d1, d2, d3);
        this.setStroke(stroke);
        this.setStrokeWidth(strokeWidth);
    }

    /**
     * Metodo che restituisce la rappresentazione <i>in stringa</i> del segmento
     *
     * @return Stringa che rappresenta il segmento
     */
    @Override
    public String toString() {
        return "Line;"
                + this.getStartX() + ";"
                + this.getStartY() + ";"
                + this.getEndX() + ";"
                + this.getEndY() + ";"
                + this.getStroke() + ";"
                + this.getStrokeWidth() + ";"
                + this.getRotate();
    }

    public static Line stringToLine(String string) {
        String[] values = string.split(";");
        LineAdapter l = new LineAdapter(Double.parseDouble(values[0]),
                Double.parseDouble(values[1]),
                Double.parseDouble(values[2]),
                Double.parseDouble(values[3]),
                Paint.valueOf(values[4]),
                Double.parseDouble(values[5]));
        l.setRotate(Double.parseDouble(values[6]));
        return l;
    }

    public double getLengthX() {
        return x;
    }

    public void setLengthX(double lengthX) {
        this.x = lengthX;
    }

    public double getLengthY() {
        return y;
    }

    public void setLengthY(double lengthY) {
        this.y = lengthY;
    }

    /**
     * Questo metodo serve a traslare un segmento in modo che il suo punto di
     * partenza (startX, startY) venga posizionato nelle nuove coordinate (x,
     * y).
     * <p>
     * L'intero segmento viene spostato della stessa quantità, quindi anche il
     * punto finale (endX, endY) si muove mantenendo la stessa distanza relativa
     * dal punto di partenza.
     * </p>
     *
     * @param x coordinata orizzontale del nuovo punto di partenza
     * @param y coordinata verticale del nuovo punto di partenza
     */
    @Override
    public void move(double x, double y) {
        // 1) Punto di partenza “vorrei” = (x, y)
        double proposedStartX = x;
        double proposedStartY = y;
        // 2) Punto finale “vorrei” = (startX + this.x, startY + this.y)
        double proposedEndX = proposedStartX + this.x;
        double proposedEndY = proposedStartY + this.y;

        // 3) Verifico il bordo superiore (Y più piccolo fra start e end)
        double minY = Math.min(proposedStartY, proposedEndY);
        if (minY < 0) {
            // se minY < 0, sposto in basso entrambi di -minY
            double shiftY = -minY;
            proposedStartY += shiftY;
            proposedEndY += shiftY;
        }

        // 4) Verifico il bordo sinistro (X più piccolo fra start e end)
        double minX = Math.min(proposedStartX, proposedEndX);
        if (minX < 0) {
            double shiftX = -minX;
            proposedStartX += shiftX;
            proposedEndX += shiftX;
        }

        // 5) Assegno definitivamente
        this.setStartX(proposedStartX);
        this.setStartY(proposedStartY);
        this.setEndX(proposedEndX);
        this.setEndY(proposedEndY);

        // NOTA: Non serve aggiornare this.x e this.y, perché
        //   this.x = (endX - startX), this.y = (endY - startY)
        // resta invariato dopo la “clampata”.
    }

    /**
     * Method that allows you to stretch the line.
     *
     * @param x coordinate of the horizontal axis.
     * @param y coordinate of the vertical axis.
     */
    @Override
    public void stretch(double x, double y) {
        this.setEndX(x);
        this.setEndY(y);
        this.x = x - this.getStartX();
        this.y = y - this.getStartY();
    }

    /**
     * Metodo per ridimensionare il segmento scalando le sue dimensioni secondo
     * il fattore di ridimensionamento <i>r</i>.
     *
     * @param r fattore di ridimensionamento
     */
    @Override
    public void newResize(double r) {
        this.x = this.x * r;
        this.y = this.y * r;
        this.setEndX(this.getStartX() + this.x);
        this.setEndY(this.getStartY() + this.y);
    }

    /**
     * Metodo che aiuta a ruotare la linea
     *
     * @param r angolo in gradi
     */
    @Override
    public void rotate(double r) {
        this.setRotate(r);
    }

    @Override
    public double getRotationAngle() {return this.rotationAngle;}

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
        double xEndPoint = this.getEndX();
        this.setEndX(this.getStartX());
        this.setStartX(xEndPoint);
        this.setRotationAngle(-this.rotationAngle);
    }

    /**
     * Metodo per specchiare orizzontalmente
     */
    @Override
    public void mirrorHorizontal() {
        double yEndPoint = this.getEndY();
        this.setEndY(this.getStartY());
        this.setStartY(yEndPoint);
        this.setRotationAngle(360 - this.rotationAngle);
    }

    /**
     * Metodo usato per spostare di un parametro <i>s</i> il segmento dopo il
     * paste.
     * <p>
     * I due parametri di move rappresentano le nuove coordinate del punto di
     * partenza del segmento. In questo caso, il segmento viene traslato di
     * <i>s</i> sia sull'asse x che sull'asse y rispetto alla posizione
     * corrente.
     * </p>
     *
     * @param r distanza da spostare
     */
    @Override
    public void moveOffset(double r) {
        this.move(this.getStartX() + r, this.getStartY() + r);
    }

    @Override
    public String toCustomString() {
        return String.format("line;%f;%f;%f;%f;%s;%f",
                getStartX(), getStartY(), getEndX(), getEndY(),
                getStroke() != null ? getStroke().toString() : "null",
                getStrokeWidth());
    }


    /**
     * Ricostruisce un oggetto `LineAdapter` a partire da una stringa formattata.
     * <p>
     * La stringa deve avere il formato prodotto da {@link #toCustomString()}, ovvero:<br>
     * <code>"line;startX;startY;endX;endY;stroke;strokeWidth"</code>
     * </p>
     * <ul>
     *   <li><code>startX</code>: coordinata X del punto iniziale</li>
     *   <li><code>startY</code>: coordinata Y del punto iniziale</li>
     *   <li><code>endX</code>: coordinata X del punto finale</li>
     *   <li><code>endY</code>: coordinata Y del punto finale</li>
     *   <li><code>stroke</code>: colore del bordo (opzionale)</li>
     *   <li><code>strokeWidth</code>: spessore del bordo (opzionale)</li>
     * </ul>
     * @param s la stringa da cui ricostruire la linea
     * @return un oggetto `LineAdapter` corrispondente ai dati forniti
     * @throws NumberFormatException se i valori numerici non sono validi
     * @throws ArrayIndexOutOfBoundsException se la stringa non contiene abbastanza parametri
     */
    public static LineAdapter fromCustomString(String s) {
        String[] p = s.split(";");
        LineAdapter l = new LineAdapter(
                Double.parseDouble(p[1].replace(",", ".")),
                Double.parseDouble(p[2].replace(",", ".")),
                Double.parseDouble(p[3].replace(",", ".")),
                Double.parseDouble(p[4].replace(",", "."))
        );
        // Imposta il colore del bordo se presente
        if (p.length > 5) {l.setStroke(javafx.scene.paint.Color.web(p[5].replace("0x", "#")));}
        // Imposta lo spessore del bordo se presente
        if (p.length > 6) {l.setStrokeWidth(Double.parseDouble(p[6].replace(",", ".")));}
        return l;
    }
}
