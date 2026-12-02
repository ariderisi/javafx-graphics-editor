package newShape;

import javafx.geometry.Bounds;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.Locale;

import static java.lang.Math.abs;

/**
 * Classe che rappresenta un oggetto di testo disegnabile e trasformabile.
 * Estende Text di JavaFX e implementa l'interfaccia NewShape per supportare
 * operazioni come spostamento, ridimensionamento, rotazione e riflessione.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class TextAdapter extends Text implements NewShape {

    private double rotationAngle = 0;
    private double fixedPointX;
    private double fixedPointY;

    /**
     * Costruttore base che inizializza un oggetto Text con posizione e
     * contenuto.
     *
     * @param x     posizione orizzontale del testo
     * @param y     posizione verticale del testo
     * @param value contenuto testuale
     */
    public TextAdapter(double x, double y, String value) {
        super(x, y, value);
        this.fixedPointX = x;
        this.fixedPointY = y;
    }

    /**
     * Costruttore esteso con colore di riempimento, colore del bordo e font.
     *
     * @param x      posizione orizzontale del testo
     * @param y      posizione verticale del testo
     * @param value  contenuto testuale
     * @param fill   colore di riempimento del testo
     * @param stroke colore del bordo del testo
     * @param font   font da utilizzare
     */
    public TextAdapter(double x, double y, String value,
                       Paint fill, Paint stroke, Font font) {
        super(x, y, value);
        this.setFill(fill);
        this.setStroke(stroke);
        this.setFont(font);
    }

    /**
     * Metodo che restituisce una rappresentazione testuale dell'oggetto
     * TextAdapter, utile per la serializzazione.
     *
     * @return stringa con i parametri del testo separati da punto e virgola
     */
    @Override
    public String toString() {
        return "Text;"
                + this.getX() + ";"
                + this.getY() + ";"
                + this.getText() + ";"
                + this.getFill() + ";"
                + this.getStroke() + ";"
                + this.getFont().getSize() + ";"
                + this.getScaleX() + ";"
                + this.getScaleY() + ";"
                + this.getRotate();
    }

    /**
     * Metodo statico per ricreare un oggetto TextAdapter a partire da una
     * stringa.
     *
     * @param string rappresentazione testuale dell'oggetto
     * @return un nuovo oggetto TextAdapter con i parametri specificati
     */
    public static Text stringToText(String string) {
        String[] values = string.split(";");
        TextAdapter t = new TextAdapter(
                Double.parseDouble(values[0]),
                Double.parseDouble(values[1]),
                values[2],
                Paint.valueOf(values[3]),
                Paint.valueOf(values[4]),
                Font.font(Double.parseDouble(values[5]))
        );
        t.setScaleX(Double.parseDouble(values[6]));
        t.setScaleY(Double.parseDouble(values[7]));
        t.setRotate(Double.parseDouble(values[8]));
        return t;
    }

    /**
     * Sposta il testo nella posizione specificata dalle coordinate (x, y),
     * assicurandosi che il testo non esca dai bordi superiore e sinistro della scena.
     * Se il bordo sinistro o superiore del testo dovesse risultare negativo dopo lo spostamento,
     * la posizione viene corretta per mantenere il testo completamente visibile.
     * Aggiorna inoltre il punto fisso utilizzato per altre trasformazioni.
     *
     * @param x nuova coordinata x desiderata per il testo (origine della baseline)
     * @param y nuova coordinata y desiderata per il testo (origine della baseline)
     */
    @Override
    public void move(double x, double y) {
        // 1) Legge la posizione corrente del Text (origine della baseline)
        double oldX = this.getX();
        double oldY = this.getY();

        // 2) Calcola lo spostamento richiesto dall'utente
        double dx = x - oldX;
        double dy = y - oldY;

        // 3) Recupera i layoutBounds del testo, che rappresentano l'ingombro
        //      effettivo del testo disegnato.
        //          minX: quanto il bordo sinistro del testo sporge rispetto
        //              alla posizione di riferimento (di solito ≤ 0).
        //          minY: quanto il bordo superiore sporge sopra la
        //              baseline (di solito < 0).
        Bounds lb = this.getLayoutBounds();
        double leftOffset = lb.getMinX(); // offset sinistro rispetto a getX()
        double topOffset = lb.getMinY();  // offset superiore rispetto a getY() (ascent)

        // 4) Calcola la nuova posizione del bordo sinistro e superiore dopo lo spostamento
        double newLeft = oldX + leftOffset + dx;
        double newTop = oldY + topOffset + dy;

        // 5) Se il bordo sinistro o superiore uscirebbe dalla scena (valore < 0), corregge lo spostamento
        if (newLeft < 0) {
            dx = -(oldX + leftOffset);
        }
        if (newTop < 0) {
            dy = -(oldY + topOffset);
        }

        // 6) Applica lo spostamento corretto
        double realX = oldX + dx;
        double realY = oldY + dy;

        this.setX(realX);
        this.setY(realY);

        // 7) Aggiorna il punto fisso, utile per altre trasformazioni (es. stretch)
        this.fixedPointX = realX;
        this.fixedPointY = realY;
    }

    /**
     * Stretcha il testo in base alle coordinate fornite. Cambia
     * dimensione e riflette orizzontalmente se necessario.
     *
     * @param x coordinata orizzontale finale
     * @param y coordinata verticale finale
     */
    @Override
    public void stretch(double x, double y) {
        double len = 2 * (x - this.fixedPointX) / this.getText().length();
        if (len < -2 || len > 2) {
            this.setFont(Font.font(abs(len)));
            this.setScaleY(2 * (y - this.fixedPointY) / this.getFont().getSize());
            if (this.fixedPointX > x) {
                super.setX(x);
                this.setScaleX(-1); // specchiatura orizzontale
            } else {
                this.setScaleX(1);
            }
        }
    }

    /**
     * Ridimensiona il testo in modo proporzionale.
     *
     * @param r fattore di ridimensionamento
     */
    @Override
    public void newResize(double r) {
        this.setFont(Font.font(this.getFont().getSize() * r));
    }

    /**
     * Ruota il testo di un certo angolo.
     *
     * @param r angolo in gradi
     */
    @Override
    public void rotate(double r) {
        this.setRotate(r);
    }

    /**
     * Restituisce l'angolo di rotazione corrente.
     *
     * @return angolo in gradi
     */
    @Override
    public double getRotationAngle() {
        return this.rotationAngle;
    }

    /**
     * Imposta l'angolo di rotazione e aggiorna la rotazione visiva.
     *
     * @param rotationAngle angolo in gradi
     */
    @Override
    public void setRotationAngle(double rotationAngle) {
        this.rotationAngle = rotationAngle;
        this.rotate(rotationAngle);
    }

    /**
     * Esegue una riflessione verticale (specchiatura lungo asse Y).
     */
    @Override
    public void mirrorVertical() {
        this.setScaleX(-1 * this.getScaleX());
        this.setRotationAngle(-this.rotationAngle);
    }

    /**
     * Esegue una riflessione orizzontale (specchiatura lungo asse X).
     */
    @Override
    public void mirrorHorizontal() {
        this.setScaleY(-1 * this.getScaleY());
        this.setRotationAngle(360 - this.rotationAngle);
    }

    /**
     * Sposta la forma incollata di un offset specifico per evitare
     * sovrapposizione.
     *
     * @param r valore di offset da applicare a X e Y
     */
    @Override
    public void moveOffset(double r) {
        this.move(this.getX() + r, this.getY() + r);
    }

    @Override
    public String toCustomString() {
        return String.format(Locale.US, "text;%f;%f;%s;%s;%s;%f;%f;%f;%f",
                getX(),
                getY(),
                getText().replace(";", "\\;"), // escapare eventuali ;
                getFill() != null ? getFill().toString() : "null",
                getStroke() != null ? getStroke().toString() : "null",
                getFont().getSize(),
                getScaleX(),
                getScaleY(),
                getRotate());
    }

    public static TextAdapter fromCustomString(String s) {
        String[] p = s.split(";");
        // Ricostruisci il testo: attenzione a `\;` se lo hai usato
        String rawText = p[3].replace("\\;", ";");

        TextAdapter t = new TextAdapter(
                Double.parseDouble(p[1]),
                Double.parseDouble(p[2]),
                rawText,
                javafx.scene.paint.Color.web(p[4]),
                javafx.scene.paint.Color.web(p[5]),
                Font.font(Double.parseDouble(p[6]))
        );
        t.setScaleX(Double.parseDouble(p[7]));
        t.setScaleY(Double.parseDouble(p[8]));
        t.setRotate(Double.parseDouble(p[9]));
        return t;
    }

}
